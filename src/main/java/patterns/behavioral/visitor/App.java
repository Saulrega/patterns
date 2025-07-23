package patterns.behavioral.visitor;

import java.util.List;

public class App {
    public static void main(String[] args) {
        List<ElementoFactura> elementos = List.of(
                new Producto("Laptop", 1200.0),
                new Servicio("Mantenimiento", 5, 80.0)
        );

        Visitante impuesto = new CalculadoraImpuestos();
        Visitante pdf = new GeneradorPDF();

        System.out.println("=== Cálculo de impuestos ===");
        for (ElementoFactura e : elementos) {
            e.aceptar(impuesto);
        }

        System.out.println("\n=== Generación de PDF ===");
        for (ElementoFactura e : elementos) {
            e.aceptar(pdf);
        }
    }
}
