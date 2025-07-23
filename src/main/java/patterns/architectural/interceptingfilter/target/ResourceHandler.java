package patterns.architectural.interceptingfilter.target;

import patterns.architectural.interceptingfilter.core.*;

public class ResourceHandler {
    public void ejecutar(Request request, Response response) {
        response.setResultado("✅ Recurso accedido con contenido: " + request.getContenido());
    }
}
