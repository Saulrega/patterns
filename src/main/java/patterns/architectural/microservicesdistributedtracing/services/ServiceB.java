package patterns.architectural.microservicesdistributedtracing.services;

import patterns.architectural.microservicesdistributedtracing.core.*;

public class ServiceB {
    public void ejecutar(TraceContext ctx) {
        var span = ctx.crearHijo("ServiceB");
        Tracer.log(span, "Procesando datos en Service B");
    }
}
