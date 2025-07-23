package patterns.architectural.interceptingfilter.app;

import patterns.architectural.interceptingfilter.core.*;
import patterns.architectural.interceptingfilter.filters.*;
import patterns.architectural.interceptingfilter.target.*;

public class App {
    public static void main(String[] args) {
        ResourceHandler handler = new ResourceHandler();
        FilterChain chain = new FilterChain(handler);

        chain.agregarFiltro(new LogFilter());
        chain.agregarFiltro(new AuthFilter());

        System.out.println("\n🔐 Usuario autorizado:");
        chain.doFilter(new Request("admin", "GET /home"), new Response());

        System.out.println("\n🚫 Usuario NO autorizado:");
        chain.doFilter(new Request("invitado", "GET /admin"), new Response());
    }
}
