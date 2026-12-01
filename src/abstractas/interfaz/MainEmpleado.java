package abstractas.interfaz;

import abstractas.modelo.Empleado;
import abstractas.modelo.EmpleadoFijo;
import abstractas.modelo.EmpleadoHoras;

import java.util.ArrayList;
import java.util.List;

public class MainEmpleado {
    static void main() {
        List<Empleado> empleados = new ArrayList<Empleado>();
        //no se puede crear objetos de una clase abstracta
       // Empleado e = new Empleado();
        empleados.add(new EmpleadoFijo("juan",1800));
        empleados.add(new EmpleadoHoras("pedro",20,20));
        empleados.add(new EmpleadoHoras("jose",40,15));
        empleados.add(new EmpleadoFijo("carlota",2500));

        for(Empleado e : empleados){
            System.out.println(e.obtenerResumen());
            System.out.println();
        }
    }
}
