package patterns.structural.privateclassdata;

public class EngineData {
    private final int horsePower;
    private final String manufacturer;
    private final double capacity;

    public EngineData(int horsePower, String manufacturer, double capacity) {
        this.horsePower = horsePower;
        this.manufacturer = manufacturer;
        this.capacity = capacity;
    }

    public int getHorsePower() { return horsePower; }
    public String getManufacturer() { return manufacturer; }
    public double getCapacity() { return capacity; }
}
