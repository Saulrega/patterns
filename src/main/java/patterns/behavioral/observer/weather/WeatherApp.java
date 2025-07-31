package patterns.behavioral.observer.weather;

public class WeatherApp implements Observer{

    private String name;

    public WeatherApp(String name) {
        this.name = name;
    }

    @Override
    public void update(String data) {
        System.out.println(this.name + " ha recibido notificación del clima: " + data);
    }
}
