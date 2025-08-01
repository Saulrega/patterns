package patterns.behavioral.visitor.vehicles;

public interface Vehicle {
    void accept(Visitor visitor);
}
