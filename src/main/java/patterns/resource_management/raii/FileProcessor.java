package patterns.resource_management.raii;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileProcessor {
    private final String filePath;

    public FileProcessor(String filePath) {
        this.filePath = filePath;
    }

    public void process() throws IOException {
        // RAII: abrir recurso en try-with-resources
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("Linea: " + line);
            }
        } // reader.close() llamado automáticamente
    }
}
