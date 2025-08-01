package patterns.behavioral.visitor.example;

public interface Attraction {

    void accept(Visitor visitor);
    int getPrice();
    String getName();

}
