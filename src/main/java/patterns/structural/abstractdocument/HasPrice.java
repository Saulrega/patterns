package patterns.structural.abstractdocument;

public interface HasPrice extends Document {
    String PROPERTY = "price";
    default Number getPrice() {
        return (Number) get(PROPERTY);
    }
}
