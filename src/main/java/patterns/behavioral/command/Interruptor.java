package patterns.behavioral.command;

public class Interruptor {
    private Comando comando;

    public void setComando(Comando comando) {
        this.comando = comando;
    }

    public void presionar() {
        if (comando != null) {
            comando.ejecutar();
        }
    }
}
