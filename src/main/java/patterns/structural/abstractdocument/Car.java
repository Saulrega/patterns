package patterns.structural.abstractdocument;

import java.util.Map;

public class Car extends AbstractDocument implements HasModel, HasPrice {
    public Car(Map<String, Object> properties) {
        super(properties);
    }
}
