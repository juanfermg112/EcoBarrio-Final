package ec.edu.udla.reciclaje.datos;

import ec.edu.udla.reciclaje.conexion.ConexionDB;
import ec.edu.udla.reciclaje.modelo.Material;
import ec.edu.udla.reciclaje.modelo.Vecino;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GestionarDatos implements IGestorDatos {

    @Override
    public boolean registrarVecino(Vecino vecino) {
        String sql = "INSERT INTO vecino (cedula, nombre, saldo_puntos) VALUES (?, ?, ?)";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, vecino.getCedula());
            stmt.setString(2, vecino.getNombre());
            stmt.setDouble(3, vecino.getSaldoPuntos());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Vecino buscarVecino(String cedula) {
        String sql = "SELECT * FROM vecino WHERE cedula = ?";
        Vecino v = null;
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cedula);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                v = new Vecino();
                v.setCedula(rs.getString("cedula"));
                v.setNombre(rs.getString("nombre"));
                v.setSaldoPuntos(rs.getDouble("saldo_puntos"));
            }
        } catch (SQLException e) { System.out.println(e.getMessage()); }
        return v;
    }

    @Override
    public List<Material> obtenerMateriales() {
        List<Material> lista = new ArrayList<>();
        String sql = "SELECT * FROM material";
        try (Connection conn = ConexionDB.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Material(rs.getInt("id_material"), rs.getString("nombre"), rs.getDouble("puntos_por_kilo")));
            }
        } catch (SQLException e) { System.out.println(e.getMessage()); }
        return lista;
    }

    @Override
    public boolean registrarReciclaje(String cedula, int idMaterial, double peso, double puntosGanados) {
        String sqlInsert = "INSERT INTO entrega (cedula_vecino, id_material, peso, puntos_ganados) VALUES (?, ?, ?, ?)";
        String sqlUpdate = "UPDATE vecino SET saldo_puntos = saldo_puntos + ? WHERE cedula = ?";
        Connection conn = null;
        try {
            conn = ConexionDB.conectar();
            conn.setAutoCommit(false);
            try (PreparedStatement stmt1 = conn.prepareStatement(sqlInsert)) {
                stmt1.setString(1, cedula);
                stmt1.setInt(2, idMaterial);
                stmt1.setDouble(3, peso);
                stmt1.setDouble(4, puntosGanados);
                stmt1.executeUpdate();
            }
            try (PreparedStatement stmt2 = conn.prepareStatement(sqlUpdate)) {
                stmt2.setDouble(1, puntosGanados);
                stmt2.setString(2, cedula);
                stmt2.executeUpdate();
            }
            conn.commit();
            return true;
        } catch (SQLException e) {
            if (conn != null) try { conn.rollback(); } catch (SQLException ex) {}
            return false;
        }
    }

    @Override
    public boolean actualizarVecino(Vecino vecino) {
        String sql = "UPDATE vecino SET nombre = ? WHERE cedula = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, vecino.getNombre());
            stmt.setString(2, vecino.getCedula());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    @Override
    public boolean eliminarVecino(String cedula) {
        String sql = "DELETE FROM vecino WHERE cedula = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cedula);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    @Override
    public List<Vecino> obtenerTopVecinos() {
        List<Vecino> lista = new ArrayList<>();
        String sql = "SELECT * FROM vecino ORDER BY saldo_puntos DESC LIMIT 3";
        try (Connection conn = ConexionDB.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Vecino v = new Vecino();
                v.setCedula(rs.getString("cedula"));
                v.setNombre(rs.getString("nombre"));
                v.setSaldoPuntos(rs.getDouble("saldo_puntos"));
                lista.add(v);
            }
        } catch (SQLException e) {}
        return lista;
    }
}