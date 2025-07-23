package patterns.behavioral.filterer;

import java.util.List;
import java.util.stream.Collectors;

public class FiltroPorPrecio implements Filtro {
    private double precioMaximo;

    public FiltroPorPrecio(double precioMaximo) {
        this.precioMaximo = precioMaximo;
    }

    @Override
    public List<Producto> aplicar(List<Producto> productos) {
        return productos.stream()
                .filter(p -> p.getPrecio() <= precioMaximo)
                .collect(Collectors.toList());
    }
}

