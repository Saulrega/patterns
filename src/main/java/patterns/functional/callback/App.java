package patterns.functional.callback;

public class App {
    public static void main(String[] args) {
        AsyncProcessor processor = new AsyncProcessor();

        System.out.println("Iniciando procesamiento...");

        processor.processData("hola mundo", result -> {
            System.out.println("Callback recibido -> " + result);
        });

        System.out.println("Haciendo otras cosas mientras tanto...");
    }
}
