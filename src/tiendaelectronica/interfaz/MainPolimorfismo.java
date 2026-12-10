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
        ejecutarPrograma((ArrayList<Dispositivo>) listaDispositivo, "Word");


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

    public static void grabarVideo(Dispositivo[] array){
        System.out.println("Grabando video");
        for(Dispositivo d: array){
            if(d instanceof CamaraSeguridad){
                boolean resultado = ((CamaraSeguridad)d).grabarVideo();
                if(resultado){
                    System.out.println("La camara "+d.getMarca() + " ha grabado el video correctamente");
                }else{
                    System.out.println("La camara "+d.getMarca() + " no ha podido grabar el video");
                }
            }
        }
    }
    public static void ejecutarPrograma(ArrayList<Dispositivo> lista, String programa){
        System.out.println("Ejecución de programas");
        for(Dispositivo d: lista){
            if(d instanceof Computador){
                boolean resultado = ((Computador)d).ejecutarPrograma(programa);
                if(resultado){
                    System.out.println("El computador "+d.getMarca() + " ha ejecutado el programa "+programa);
                }else{
                    System.out.println("El computador "+d.getMarca() + " no ha podido ejecutar el programa "+programa);
                }
            }
        }
    }

}
