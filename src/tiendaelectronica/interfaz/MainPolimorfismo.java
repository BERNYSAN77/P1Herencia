package tiendaelectronica.interfaz;

import tiendaelectronica.modelo.CamaraSeguridad;
import tiendaelectronica.modelo.Computador;
import tiendaelectronica.modelo.Dispositivo;

import java.util.ArrayList;
import java.util.List;

public class MainPolimorfismo {
    static void main() {
        Dispositivo d = new Computador(1,"hp",32);
        Dispositivo[] arrayDispositivo = new Dispositivo[3];
        List<Dispositivo> listaDispositivo = new ArrayList<Dispositivo>();


        arrayDispositivo[0] = new Computador(2,"dell",16);
        arrayDispositivo[1] = new CamaraSeguridad(3,"patito",1028);
        arrayDispositivo[2] = new Computador(4,"mac",64);
        apagarArrayDis(arrayDispositivo);
        imprimirArreglo(arrayDispositivo);
        grabarVideo(arrayDispositivo);

        listaDispositivo.add(new Computador(4,"mac",64));
        listaDispositivo.add(new Computador(2,"dell",16));
        listaDispositivo.add(new CamaraSeguridad(3,"patito",1028));
        prenderListaDis((ArrayList<Dispositivo>) listaDispositivo);
        imprimirLista((ArrayList<Dispositivo>)listaDispositivo);
        ejecutarPrograma((ArrayList<Dispositivo>) listaDispositivo,"Word");

        System.out.println(d.mostrarInformacion());
    }

    public static void apagarArrayDis(Dispositivo[] arreglo){
        System.out.println("Apagar arreglo de dispositivos");
        for(int i = 0; i < arreglo.length; i++){
            System.out.println(arreglo[i].apagar());
        }
    }
    public static void prenderListaDis(ArrayList<Dispositivo> lista){
        System.out.println("Prender lista de dispositivos");
        for(Dispositivo d: lista){
            System.out.println(d.prender());
        }
    }
    public static void imprimirArreglo(Dispositivo[] arreglo){
        System.out.println("Imprimiendo arreglo de dispositivos");
        for(Dispositivo d: arreglo){
            System.out.println(d.mostrarInformacion());
            System.out.println();
        }
    }
    public static void imprimirLista(ArrayList<Dispositivo> lista){
        System.out.println("Imprimiendo arreglo de dispositivos");
        for(Dispositivo d: lista){
            System.out.println(d.mostrarInformacion());
            System.out.println();
        }
    }
    public static void ejecutarPrograma(ArrayList<Dispositivo> lista,String programa){
        System.out.println("Invocando a ejecutar programa");
        for(Dispositivo p: lista){
            if(p instanceof Computador){

                System.out.println(((Computador)p).ejecutarPrograma(programa));
                System.out.println();
            }

        }
    }
    public static void grabarVideo(Dispositivo[] arreglo){
        System.out.println("Invocando a grabar video");
        for(Dispositivo p: arreglo){
            if(p instanceof CamaraSeguridad){

                System.out.println(((CamaraSeguridad)p).grabarVideo());
                System.out.println();
           }

        }
    }
}
