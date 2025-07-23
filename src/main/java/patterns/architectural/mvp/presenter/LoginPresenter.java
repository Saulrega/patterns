package patterns.architectural.mvp.presenter;

import patterns.architectural.mvp.model.AuthModel;
import patterns.architectural.mvp.view.LoginView;

public class LoginPresenter {
    private final AuthModel modelo;
    private final LoginView vista;

    public LoginPresenter(AuthModel modelo, LoginView vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void onLogin(String usuario, String clave) {
        if (modelo.validarCredenciales(usuario, clave)) {
            vista.mostrarResultado("✅ Login exitoso");
        } else {
            vista.mostrarResultado("❌ Usuario o clave inválidos");
        }
    }
}
