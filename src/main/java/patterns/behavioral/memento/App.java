package patterns.behavioral.memento;

public class App {
    public static void main(String[] args) {
        Texto texto = new Texto();
        Historial historial = new Historial();

        texto.escribir("Hola");
        historial.guardarEstado(texto.guardar());

        texto.escribir(" mundo!");
        historial.guardarEstado(texto.guardar());

        texto.escribir(" Este texto será eliminado...");
        System.out.println("📝 Actual: " + texto.leer());

        texto.restaurar(historial.deshacer());
        System.out.println("↩️ Deshacer: " + texto.leer());

        texto.restaurar(historial.deshacer());
        System.out.println("↩️ Deshacer otra vez: " + texto.leer());
    }
}
