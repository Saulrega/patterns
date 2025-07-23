package patterns.structural.proxy;

public class App {
    public static void main(String[] args) {
        Image img = new ProxyImage("foto.jpg");

        System.out.println("Proxy creado. Imagen aún no cargada.");

        // Solo se carga al mostrar
        img.display();

        System.out.println("Imagen mostrada nuevamente:");
        img.display();
    }
}
