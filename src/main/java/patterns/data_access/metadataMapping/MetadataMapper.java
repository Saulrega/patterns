package patterns.data_access.metadataMapping;

import org.json.JSONObject;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.lang.reflect.Field;

public class MetadataMapper {

    public static void mapAndPrint(Object obj, String mappingPath) throws Exception {
        String content = new String(Files.readAllBytes(Paths.get(mappingPath)));
        JSONObject json = new JSONObject(content);

        String className = obj.getClass().getSimpleName();
        JSONObject entityMap = json.getJSONObject(className);
        JSONObject columns = entityMap.getJSONObject("columns");

        System.out.println("Insert into table: " + entityMap.getString("table"));

        for (String field : columns.keySet()) {
            String column = columns.getString(field);
            Field f = obj.getClass().getDeclaredField(field);
            f.setAccessible(true);
            Object value = f.get(obj);
            System.out.println("Columna: " + column + " → Valor: " + value);
        }
    }

    public static void main(String[] args) throws Exception {
        Cliente cliente = new Cliente(1, "Ana", "ana@email.com");
        mapAndPrint(cliente, "src/main/java/data_access/patterns/metadataMapping/mapping.json");
    }
}