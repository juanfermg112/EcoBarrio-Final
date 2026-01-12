package ec.edu.udla.reciclaje.modelo;

public class Material {
    private int id;
    private String nombre;
    private double puntosPorKilo;

    public Material() {}

    public Material(int id, String nombre, double puntosPorKilo) {
        this.id = id;
        this.nombre = nombre;
        this.puntosPorKilo = puntosPorKilo;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPuntosPorKilo() { return puntosPorKilo; }
    public void setPuntosPorKilo(double puntosPorKilo) { this.puntosPorKilo = puntosPorKilo; }
}