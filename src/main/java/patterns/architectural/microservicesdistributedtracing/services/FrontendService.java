package patterns.architectural.microservicesdistributedtracing.services;

import patterns.architectural.microservicesdistributedtracing.core.*;

public class FrontendService {
    private final ServiceA serviceA = new ServiceA();

    public void procesarRequest() {
        var ctx = TraceContext.iniciarNuevoTrace();
        Tracer.log(ctx, "Request recibida en Frontend");
        serviceA.ejecutar(ctx);
    }
}
