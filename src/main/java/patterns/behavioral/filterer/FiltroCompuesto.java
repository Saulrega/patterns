package patterns.behavioral.filterer;

import java.util.List;

public class FiltroCompuesto implements Filtro {
    private Filtro[] filtros;

    public FiltroCompuesto(Filtro... filtros) {
        this.filtros = filtros;
    }

    @Override
    public List<Producto> aplicar(List<Producto> productos) {
        List<Producto> resultado = productos;
        for (Filtro filtro : filtros) {
            resultado = filtro.aplicar(resultado);
        }
        return resultado;
    }
}

