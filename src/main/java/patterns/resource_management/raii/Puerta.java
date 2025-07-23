package patterns.resource_management.raii;

public class Puerta implements AutoCloseable{

    public Puerta(){
        System.out.println("La puerta se abre");
    }

    @Override
    public void close() throws Exception {
        System.out.println("Puerta se cierra");
    }
}
