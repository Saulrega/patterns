package patterns.behavioral.partialresponse;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;

public class JsonUtil {
    public static void imprimirComoJson(Map<String, Object> datos) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(datos);
            System.out.println(json);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

