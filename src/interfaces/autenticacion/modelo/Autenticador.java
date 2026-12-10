package interfaces.autenticacion.modelo;

public interface Autenticador {
    boolean autenticar(String usuario, String secreto);
}
