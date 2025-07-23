package patterns.behavioral.filterer;

import java.util.List;

public interface Filtro {
    List<Producto> aplicar(List<Producto> productos);
}

