package patterns.architectural.microservicesdistributedtracing.services;

import patterns.architectural.microservicesdistributedtracing.core.*;

public class ServiceA {
    private final ServiceB serviceB = new ServiceB();

    public void ejecutar(TraceContext ctx) {
        var span = ctx.crearHijo("ServiceA");
        Tracer.log(span, "Validando en Service A");
        serviceB.ejecutar(span);
    }
}
