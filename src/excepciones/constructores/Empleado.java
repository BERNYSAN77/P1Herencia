package excepciones.constructores;

public class Empleado {
    private String nombre;
    private int horas;
    private int valorHora;

    public Empleado(String nombre, int horas, int valorHora) {
        if(nombre == null || nombre.trim().isEmpty() || horas < 0 || valorHora < 0){
            throw new NullPointerException();
        }
        this.nombre = nombre;
        this.horas = horas;
        this.valorHora = valorHora;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "nombre='" + nombre + '\'' +
                ", horas=" + horas +
                ", valorHora=" + valorHora +
                '}';
    }
}
