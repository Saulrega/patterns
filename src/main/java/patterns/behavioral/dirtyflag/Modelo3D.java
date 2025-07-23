package patterns.behavioral.dirtyflag;

public class Modelo3D {
    private String textura;
    private boolean dirty = true;

    public void setTextura(String textura) {
        this.textura = textura;
        this.dirty = true; // el estado ha cambiado
    }

    public String getTextura() {
        return textura;
    }

    public boolean isDirty() {
        return dirty;
    }

    public void limpiarBandera() {
        this.dirty = false;
    }
}

