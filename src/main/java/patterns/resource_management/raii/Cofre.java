package patterns.resource_management.raii;

import java.io.Closeable;
import java.io.IOException;

public class Cofre implements Closeable {

    public Cofre(){
        System.out.println("Cofre abierto");
    }

    @Override
    public void close() throws IOException {
        System.out.println("Cofre se cierra");
    }
}
