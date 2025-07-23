package patterns.behavioral.command;

public class App {
    public static void main(String[] args) {
        Luz luz = new Luz();

        Comando encender = new ComandoEncenderLuz(luz);
        Comando apagar = new ComandoApagarLuz(luz);

        Interruptor interruptor = new Interruptor();

        System.out.println("Presionando botón para encender:");
        interruptor.setComando(encender);
        interruptor.presionar();

        System.out.println("Presionando botón para apagar:");
        interruptor.setComando(apagar);
        interruptor.presionar();
    }
}
