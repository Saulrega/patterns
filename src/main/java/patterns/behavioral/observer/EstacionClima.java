package patterns.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public class EstacionClima implements Sujeto {
    private final List<Observador> observadores = new ArrayList<>();
    private float temperatura;

    @Override
    public void registrarObservador(Observador o) {
        observadores.add(o);
    }

    @Override
    public void removerObservador(Observador o) {
        observadores.remove(o);
    }

    @Override
    public void notificarObservadores() {
        for (Observador o : observadores) {
            o.actualizar(temperatura);
        }
    }

    public void setTemperatura(float temperatura) {
        this.temperatura = temperatura;
        notificarObservadores();
    }
}

