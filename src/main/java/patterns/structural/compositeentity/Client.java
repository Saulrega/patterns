package patterns.structural.compositeentity;

public class Client {
    private CompositeEntity entity = new CompositeEntity();

    public void setData(String data1, String data2) {
        entity.setData(data1, data2);
    }

    public void printData() {
        for (String data : entity.getData()) {
            System.out.println("Dato: " + data);
        }
    }
}
