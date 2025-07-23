package patterns.integration.canonicaldatamodel;

import org.json.JSONObject;

public class TranslatorA {
    public CanonicalCustomer toCanonical(String json) {
        JSONObject obj = new JSONObject(json);
        return new CanonicalCustomer(
                obj.getString("customerId"),
                obj.getString("name"),
                obj.getString("mail")
        );
    }
}
