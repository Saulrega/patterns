package patterns.behavioral.observer;

import patterns.behavioral.observer.example.Observer;
import patterns.behavioral.observer.example.Subscriber;
import patterns.behavioral.observer.example.YoutubeChannel;
import patterns.behavioral.observer.weather.WeatherApp;
import patterns.behavioral.observer.weather.WeatherStation;

/**
 * ! Patrón Observer
 * El patrón Observer es un patrón de diseño de comportamiento que establece una relación de uno a
 * muchos entre un objeto, llamado sujeto, y otros objetos, llamados observadores, que son notificados
 * y actualizados automáticamente por el sujeto cuando se producen cambios en su estado.
 *
 * * Es útil cuando necesitamos que varios objetos estén pendientes de los cambios
 *
 * !No confundirlo con RXJS Observables
 *
 * https://refactoring.guru/es/design-patterns/observer
 */
public class ObserverApp {
    public static void main(String[] args) {
//        YoutubeChannel channel = new YoutubeChannel("Concinando con Saul");
//
//        Observer pedro = new Subscriber("Pedro");
//        Observer juan = new Subscriber("Juan");
//        Observer juana = new Subscriber("Juana");
//
//        channel.subscribe(pedro);
//        channel.subscribe(juana);
//
//        channel.uploadVideo("Receta de Tamales");
//
//         channel.subscribe(juan);
//
//        channel.uploadVideo("Receta de Pastor");
//
//        channel.unsubscribe(pedro);
//
//        channel.uploadVideo("Receta de Pay");

        WeatherStation weatherStation = new WeatherStation();

        // Crear aplicaciones
        WeatherApp flutterWeatherApp = new WeatherApp("Flutter WeatherApp");
        WeatherApp reactNativeWeatherApp = new WeatherApp("React Native WeatherApp");
        WeatherApp weatherTrackerApp = new WeatherApp("Weather Tracker App");

        // Suscribir aplicaciones a la estación meteorológica
        weatherStation.subscribe(flutterWeatherApp);
        weatherStation.subscribe(reactNativeWeatherApp);

        // Actualizar el clima
        weatherStation.setWeather("Lluvioso");

        // Agregar una nueva aplicación
        weatherStation.subscribe(weatherTrackerApp);
        weatherStation.setWeather("Nublado");

        // Una aplicación se da de baja
        weatherStation.unsubscribe(reactNativeWeatherApp);
        weatherStation.setWeather("Tormenta eléctrica");
    }
}
