package patterns.structural.privateclassdata;

public class Engine {
    private final EngineData data;

    public Engine(int horsePower, String manufacturer, double capacity) {
        this.data = new EngineData(horsePower, manufacturer, capacity);
    }

    public void start() {
        System.out.println("Motor encendido (" +
                data.getHorsePower() + " HP, " +
                data.getCapacity() + "L) de " +
                data.getManufacturer());
    }

    public void stop() {
        System.out.println("Motor apagado");
    }
}
