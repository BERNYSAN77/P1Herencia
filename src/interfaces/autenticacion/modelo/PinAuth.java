package interfaces.autenticacion.modelo;

public class PinAuth implements Autenticador{
    @Override
    public boolean autenticar(String usuario, String secreto) {
        if(usuario != null && !usuario.trim().isEmpty()){
            if(secreto != null && !secreto.trim().isEmpty()){
                if(secreto.matches("[0-9]{4}")){
                    return true;
                }
            }
        }
        return false;
    }
}
