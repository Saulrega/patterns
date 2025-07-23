package patterns.architectural.microservicesdistributedtracing.core;

import java.util.UUID;

public class TraceContext {
    private final String traceId;
    private final String spanId;

    public TraceContext(String traceId, String spanId) {
        this.traceId = traceId;
        this.spanId = spanId;
    }

    public static TraceContext iniciarNuevoTrace() {
        return new TraceContext(UUID.randomUUID().toString(), "root");
    }

    public TraceContext crearHijo(String spanId) {
        return new TraceContext(this.traceId, spanId);
    }

    public String getTraceId() { return traceId; }
    public String getSpanId() { return spanId; }

    @Override
    public String toString() {
        return "[traceId=" + traceId + ", spanId=" + spanId + "]";
    }
}
