package excepciones.constructores;

public class MainEmpleado {
    static void main() {
        try{
            Empleado e = new Empleado(null,-1,-1);
            Empleado e1 = new Empleado("juan", 5,20);
        }catch(NullPointerException npe){
            System.out.println("Datos inválidos para crear el objeto");

        }


    }
}
