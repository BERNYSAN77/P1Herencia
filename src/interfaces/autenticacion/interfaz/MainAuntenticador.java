package interfaces.autenticacion.interfaz;

import interfaces.autenticacion.modelo.Autenticador;
import interfaces.autenticacion.modelo.PasswordAuth;
import interfaces.autenticacion.modelo.PinAuth;
import interfaces.autenticacion.modelo.TokenAuth;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainAuntenticador {
    static void main() {
        List<Autenticador> autenticadores = new ArrayList<>();
        autenticadores.add(new PasswordAuth());
        autenticadores.add(new PinAuth());
        autenticadores.add(new TokenAuth());

        ArrayList<String> secretos = new ArrayList<>(
            Arrays.asList("TKN-1234","1234","clave segura"));

        String usuario = "admin";
        for(String s : secretos){
            System.out.println("Prueba: "+s);
            for(Autenticador a: autenticadores){
                boolean resultado = a.autenticar(usuario,s);
                System.out.println(a.getClass().getSimpleName()+ " "+resultado);
            }

        }
    }
}
