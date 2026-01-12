package ec.edu.udla.reciclaje.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    // Ajusta tu usuario y contraseña si son diferentes
    private static final String URL = "jdbc:mysql://localhost:3306/db_reciclaje";
    private static final String USER = "root"; 
    private static final String PASSWORD = "EcoBarrio_2026*"; // O la que tengas tú

    public static Connection conectar() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Carga el driver
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver JDBC", e);
        }
    }
}