package patterns.architectural.interceptingfilter.filters;

import patterns.architectural.interceptingfilter.core.*;

public class LogFilter implements Filter {
    @Override
    public void ejecutar(Request request, Response response, FilterChain chain) {
        System.out.println("📜 [Log] Usuario: " + request.getUsuario());
        chain.doFilter(request, response);
    }
}
