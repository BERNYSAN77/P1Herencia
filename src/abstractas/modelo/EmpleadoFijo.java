package abstractas.modelo;

public class EmpleadoFijo extends Empleado{
    private double salarioBase;

    public EmpleadoFijo(String nombre, double salarioBase) {
        super(nombre);
        this.salarioBase = salarioBase;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    @Override
    public double calcularPago() {
        return salarioBase - (salarioBase *0.094);
    }
}
