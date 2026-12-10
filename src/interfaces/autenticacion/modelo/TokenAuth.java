package interfaces.autenticacion.modelo;

public class TokenAuth implements Autenticador{
    @Override
    public boolean autenticar(String usuario, String secreto) {
        if(usuario != null && !usuario.trim().isEmpty()){
            if(secreto != null && !secreto.trim().isEmpty()){
                if(secreto.startsWith("TKN-")){
                    return true;
                }
            }
        }
        return false;
    }
}
