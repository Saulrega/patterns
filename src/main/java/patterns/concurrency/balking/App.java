package patterns.concurrency.balking;

public class App {
    public static void main(String[] args) throws InterruptedException {
        BalkingSaver saver = new BalkingSaver();

        // Primer llamado: inicia guardado
        saver.save();

        // Segundo llamado inmediatamente: se ignora
        saver.save();

        Thread.sleep(1500);

        // Después que termina, vuelve a aceptar guardado
        saver.save();
    }
}
