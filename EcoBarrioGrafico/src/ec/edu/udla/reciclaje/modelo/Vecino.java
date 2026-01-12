package ec.edu.udla.reciclaje.modelo;

public class Vecino extends Persona {
    private double saldoPuntos;

    public Vecino() { super(); }

    public Vecino(String cedula, String nombre, double saldoPuntos) {
        super(cedula, nombre);
        this.saldoPuntos = saldoPuntos;
    }

    public double getSaldoPuntos() { return saldoPuntos; }
    public void setSaldoPuntos(double saldoPuntos) { this.saldoPuntos = saldoPuntos; }

    @Override
    public void mostrarRol() {
        System.out.println("Rol: Vecino Reciclador");
    }
}