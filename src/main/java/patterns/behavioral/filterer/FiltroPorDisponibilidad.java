package patterns.behavioral.filterer;

import java.util.List;
import java.util.stream.Collectors;

public class FiltroPorDisponibilidad implements Filtro {

    @Override
    public List<Producto> aplicar(List<Producto> productos) {
        return productos.stream()
                .filter(Producto::isDisponible)
                .collect(Collectors.toList());
    }
}

