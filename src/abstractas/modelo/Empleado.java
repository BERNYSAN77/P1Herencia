package abstractas.modelo;

public abstract class Empleado {
    private String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
    public abstract  double calcularPago();

    public String obtenerResumen(){
        return "Nombre: "+nombre+"\nSalario: "+calcularPago();
    }
}
