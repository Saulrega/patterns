package patterns.data_access.serializedlob;

public class ClienteEntity {
    private int id;
    private String jsonData; // campo LOB en base de datos

    public ClienteEntity(int id, String jsonData) {
        this.id = id;
        this.jsonData = jsonData;
    }

    public int getId() { return id; }
    public String getJsonData() { return jsonData; }
}
