package abstractas.modelo;

public class EmpleadoHoras extends Empleado{
    private int horas;
    private double valorHora;

    public EmpleadoHoras(String nombre, int horas, double valorHora) {
        super(nombre);
        this.horas = horas;
        this.valorHora = valorHora;
    }

    @Override
    public double calcularPago() {
        return horas * valorHora;
    }
}
