package ec.edu.udla.reciclaje.datos;

import ec.edu.udla.reciclaje.modelo.Material;
import ec.edu.udla.reciclaje.modelo.Vecino;
import java.util.List;

public interface IGestorDatos {
    boolean registrarVecino(Vecino vecino);
    Vecino buscarVecino(String cedula);
    List<Material> obtenerMateriales();
    boolean registrarReciclaje(String cedula, int idMaterial, double peso, double puntosGanados);
    boolean actualizarVecino(Vecino vecino);
    boolean eliminarVecino(String cedula);
    List<Vecino> obtenerTopVecinos();
}
