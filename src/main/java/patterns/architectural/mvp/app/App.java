package patterns.architectural.mvp.app;

import patterns.architectural.mvp.model.AuthModel;
import patterns.architectural.mvp.presenter.LoginPresenter;
import patterns.architectural.mvp.view.LoginConsoleView;

public class App {
    public static void main(String[] args) {
        var modelo = new AuthModel();
        var vista = new LoginConsoleView();
        var presentador = new LoginPresenter(modelo, vista);

        presentador.onLogin("admin", "1234");
        presentador.onLogin("user", "password");
    }
}
