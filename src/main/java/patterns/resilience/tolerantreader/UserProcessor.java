package patterns.resilience.tolerantreader;

import org.json.JSONObject;

public class UserProcessor {
    public void processUserData(String json) {
        JSONObject obj = new JSONObject(json);

        String name = obj.optString("name", "Desconocido");
        int age = obj.optInt("age", -1);

        System.out.println("Procesando usuario: " + name + ", edad: " + age);
    }
}
