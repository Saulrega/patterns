package patterns.behavioral.command;

public class ComandoApagarLuz implements Comando {
    private final Luz luz;

    public ComandoApagarLuz(Luz luz) {
        this.luz = luz;
    }

    @Override
    public void ejecutar() {
        luz.apagar();
    }
}

