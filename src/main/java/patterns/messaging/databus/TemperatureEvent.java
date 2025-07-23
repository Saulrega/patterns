package patterns.messaging.databus;

public class TemperatureEvent {
    private final double temperature;

    public TemperatureEvent(double temperature) {
        this.temperature = temperature;
    }

    public double getTemperature() {
        return temperature;
    }
}
