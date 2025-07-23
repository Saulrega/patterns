package patterns.behavioral.filterer;

import java.util.List;
import java.util.stream.Collectors;

public class FiltroPorCategoria implements Filtro {
    private String categoria;

    public FiltroPorCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public List<Producto> aplicar(List<Producto> productos) {
        return productos.stream()
                .filter(p -> p.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }
}

