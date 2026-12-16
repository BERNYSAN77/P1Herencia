package excepciones.conceptos;

import java.util.Scanner;

public class MainExcepciones {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String nombre = null;
        int edad = 0;
        try{
            System.out.print("Ingrese su nombre: ");
            nombre = sc.nextLine();
            System.out.print("Ingrese su edad: ");
            edad = Integer.parseInt(sc.nextLine());

        }catch(NumberFormatException nfe){
            System.out.println("edad esperaba un número");
        }
        System.out.println("Hola "+nombre+ " tu edad es "+edad);
        try{
            String direccion = null;
            System.out.println(direccion.equals("Quito"));
        }catch(NumberFormatException nfe){
            System.out.println("edad esperaba un número");
        }catch(NullPointerException npe){
            System.out.println("no se ha leìdo ni inicializado la direcciòn");
        }catch (Exception e){
            System.out.println("se produjo algún error");
        }
        System.out.println("fin del programa");

    }
}
