package patterns.data_access.serializedentity;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ClienteStore {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static void guardar(Cliente cliente, String path) throws Exception {
        String json = mapper.writeValueAsString(cliente);
        Files.write(Paths.get(path), json.getBytes());
    }

    public static Cliente leer(String path) throws Exception {
        String json = new String(Files.readAllBytes(Paths.get(path)));
        return mapper.readValue(json, Cliente.class);
    }
}

