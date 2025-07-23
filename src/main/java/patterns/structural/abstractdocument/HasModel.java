package patterns.structural.abstractdocument;

public interface HasModel extends Document {
    String PROPERTY = "model";
    default String getModel() {
        return (String) get(PROPERTY);
    }
}
