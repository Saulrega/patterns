package patterns.behavioral.observer.weather;

public class WeatherStation {

    private final EventManager manager;
    private String weatherData = "Soleado";

    public WeatherStation() {
        this.manager = new EventManager();
    }

    public void subscribe(Observer observer) {
        System.out.println("Nueva aplicación suscrita al sistema meteorológico.");
        manager.subscribe(observer);
    }

    public void unsubscribe(Observer observer){
        System.out.println("Una aplicación se ha dado de baja");
        manager.unsubscribe(observer);
    }

    public void setWeather(String weatherData) {

        System.out.println("\nClima actualizado: " + weatherData);
        this.weatherData  = weatherData;

        manager.notifyListeners("Se actualiza clima: " + weatherData);
    }
}
