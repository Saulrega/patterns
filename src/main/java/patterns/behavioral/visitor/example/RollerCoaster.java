package patterns.behavioral.visitor.example;

public class RollerCoaster implements Attraction{

    private int price = 50;

    public int getPrice() {
        return price;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitRollerCoaster(this);
    }

    public String getName(){
        return "RollerCoaster attraction";
    }
}
