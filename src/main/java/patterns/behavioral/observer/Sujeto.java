package patterns.behavioral.observer;

public interface Sujeto {
    void registrarObservador(Observador o);
    void removerObservador(Observador o);
    void notificarObservadores();
}

