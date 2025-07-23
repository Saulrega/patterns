package patterns.structural.abstractdocument;

import java.util.Map;

public class App {
    public static void main(String[] args) {
        Map<String, Object> carProps = Map.of(
                "model", "Fiat Uno",
                "price", 5000
        );

        Car car = new Car(carProps);

        System.out.println("Modelo: " + car.getModel());
        System.out.println("Precio: $" + car.getPrice());
    }
}
