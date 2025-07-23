package patterns.messaging.eventaggregator;

public class App {
    public static void main(String[] args) {
        EventAggregator aggregator = new EventAggregator();

        // Listener para logging
        aggregator.subscribe(event -> {
            if (event instanceof ButtonClickedEvent) {
                System.out.println("Log: Botón clickeado -> " + ((ButtonClickedEvent) event).getButtonId());
            }
        });

        // Listener para trigger de acción
        aggregator.subscribe(event -> {
            if (event instanceof ButtonClickedEvent) {
                String id = ((ButtonClickedEvent) event).getButtonId();
                if ("saveBtn".equals(id)) {
                    System.out.println("Guardando datos...");
                }
            }
        });

        // Simula clicks en botones
        aggregator.publish(new ButtonClickedEvent("saveBtn"));
        aggregator.publish(new ButtonClickedEvent("cancelBtn"));
    }
}
