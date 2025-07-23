package patterns.structural.compositeentity;

public class App {
    public static void main(String[] args) {
        Client client = new Client();
        client.setData("Entidad principal", "Entidad dependiente");
        client.printData();
    }
}
