package patterns.behavioral.filterer;

import java.util.Arrays;
import java.util.List;

public class App {
    public static void main(String[] args) {
        List<Producto> productos = Arrays.asList(
                new Producto("Laptop", "Electrónica", 1200.0, true),
                new Producto("Smartphone", "Electrónica", 800.0, false),
                new Producto("Cafetera", "Hogar", 150.0, true),
                new Producto("Silla", "Muebles", 85.0, true),
                new Producto("Televisor", "Electrónica", 600.0, true)
        );

        Filtro filtro = new FiltroCompuesto(
                new FiltroPorCategoria("Electrónica"),
                new FiltroPorPrecio(1000.0),
                new FiltroPorDisponibilidad()
        );

        List<Producto> productosFiltrados = filtro.aplicar(productos);
        productosFiltrados.forEach(System.out::println);
    }
}

