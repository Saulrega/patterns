package patterns.messaging.databus;

public class App {
    public static void main(String[] args) {
        DataBus bus = new DataBus();

        // Subscriber 1: Logging
        bus.subscribe(event -> {
            if (event instanceof TemperatureEvent) {
                System.out.println("Logger -> Temperatura recibida: " + ((TemperatureEvent) event).getTemperature());
            }
        });

        // Subscriber 2: Alarma si temperatura > 30
        bus.subscribe(event -> {
            if (event instanceof TemperatureEvent) {
                double temp = ((TemperatureEvent) event).getTemperature();
                if (temp > 30) {
                    System.out.println("Alarma -> Temperatura alta detectada!");
                }
            }
        });

        // Publica eventos
        bus.publish(new TemperatureEvent(22.5));
        bus.publish(new TemperatureEvent(35.2));
    }
}
