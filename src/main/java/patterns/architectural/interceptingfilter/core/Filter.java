package patterns.architectural.interceptingfilter.core;

public interface Filter {
    void ejecutar(Request request, Response response, FilterChain chain);
}
