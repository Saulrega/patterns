package patterns.architectural.mvvm.model;

public class SesionModel {
    private boolean activa = false;

    public boolean isActiva() {
        return activa;
    }

    public void iniciarSesion() {
        activa = true;
    }

    public void cerrarSesion() {
        activa = false;
    }
}
