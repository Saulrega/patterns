package patterns.architectural.mvvm.viewmodel;

import patterns.architectural.mvvm.model.SesionModel;

import java.util.function.Consumer;

public class SesionViewModel {
    private final SesionModel modelo;
    private Consumer<String> listener;

    public SesionViewModel(SesionModel modelo) {
        this.modelo = modelo;
    }

    public void toggleSesion() {
        if (modelo.isActiva()) {
            modelo.cerrarSesion();
        } else {
            modelo.iniciarSesion();
        }
        notificarVista();
    }

    public void bind(Consumer<String> listener) {
        this.listener = listener;
        notificarVista();
    }

    private void notificarVista() {
        if (listener != null) {
            String estado = modelo.isActiva() ? "✅ Sesión activa" : "🚪 Sesión cerrada";
            listener.accept(estado);
        }
    }
}
