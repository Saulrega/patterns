package patterns.architectural.interceptingfilter.filters;

import patterns.architectural.interceptingfilter.core.*;

public class AuthFilter implements Filter {
    @Override
    public void ejecutar(Request request, Response response, FilterChain chain) {
        if (!"admin".equals(request.getUsuario())) {
            response.setResultado("❌ Acceso denegado");
            response.render();
        } else {
            chain.doFilter(request, response);
        }
    }
}
