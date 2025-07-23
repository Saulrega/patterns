package patterns.behavioral.memento;

public class Texto {
    private String contenido = "";

    public void escribir(String texto) {
        contenido += texto;
    }

    public String leer() {
        return contenido;
    }

    public TextoMemento guardar() {
        return new TextoMemento(contenido);
    }

    public void restaurar(TextoMemento memento) {
        this.contenido = memento.getEstado();
    }
}
