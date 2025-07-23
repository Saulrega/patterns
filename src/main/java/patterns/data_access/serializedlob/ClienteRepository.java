package patterns.data_access.serializedlob;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;

public class ClienteRepository {
    private final Map<Integer, ClienteEntity> tablaSimulada = new HashMap<>();
    private final ObjectMapper mapper = new ObjectMapper();

    public void guardar(int id, Cliente cliente) throws Exception {
        String json = mapper.writeValueAsString(cliente);
        tablaSimulada.put(id, new ClienteEntity(id, json));
    }

    public Cliente obtener(int id) throws Exception {
        ClienteEntity entity = tablaSimulada.get(id);
        if (entity == null) return null;
        return mapper.readValue(entity.getJsonData(), Cliente.class);
    }
}
