package patterns.architectural.servicetoworker.core;

public interface Action {
    void ejecutar(Request req, Response res);
}
