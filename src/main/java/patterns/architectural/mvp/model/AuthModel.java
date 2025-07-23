package patterns.architectural.mvp.model;

public class AuthModel {
    public boolean validarCredenciales(String usuario, String clave) {
        return "admin".equals(usuario) && "1234".equals(clave);
    }
}
