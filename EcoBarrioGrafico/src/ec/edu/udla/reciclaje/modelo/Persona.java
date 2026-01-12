package ec.edu.udla.reciclaje.modelo;

public abstract class Persona {
    protected String cedula;
    protected String nombre;

    public Persona() {}

    public Persona(String cedula, String nombre) {
        this.cedula = cedula;
        this.nombre = nombre;
    }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public abstract void mostrarRol();
}