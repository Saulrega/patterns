package patterns.architectural.interceptingfilter.core;

import patterns.architectural.interceptingfilter.target.ResourceHandler;

import java.util.ArrayList;
import java.util.List;

public class FilterChain {
    private final List<Filter> filtros = new ArrayList<>();
    private final ResourceHandler destino;
    private int indice = 0;

    public FilterChain(ResourceHandler destino) {
        this.destino = destino;
    }

    public void agregarFiltro(Filter filtro) {
        filtros.add(filtro);
    }

    public void doFilter(Request request, Response response) {
        if (indice < filtros.size()) {
            filtros.get(indice++).ejecutar(request, response, this);
        } else {
            destino.ejecutar(request, response);
            indice = 0;
        }
    }
}
