package patterns.architectural.mvp.view;

public class LoginConsoleView implements LoginView {
    @Override
    public void mostrarResultado(String mensaje) {
        System.out.println("📣 Resultado: " + mensaje);
    }
}
