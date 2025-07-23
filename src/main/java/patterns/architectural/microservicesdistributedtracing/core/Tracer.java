package patterns.architectural.microservicesdistributedtracing.core;

public class Tracer {
    public static void log(TraceContext ctx, String mensaje) {
        System.out.println("📍 " + mensaje + " " + ctx);
    }
}
