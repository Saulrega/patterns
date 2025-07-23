package patterns.structural.virtualproxy;

public class App {
    public static void main(String[] args) {
        Image image = new ProxyImage("foto_gigante.jpg");

        System.out.println("Proxy creado. La imagen aún no se carga...");

        System.out.println("\nPrimera llamada a display():");
        image.display(); // Aquí se carga la imagen real

        System.out.println("\nSegunda llamada a display():");
        image.display(); // Aquí no vuelve a cargar
    }
}
