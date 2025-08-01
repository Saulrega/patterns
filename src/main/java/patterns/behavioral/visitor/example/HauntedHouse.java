package patterns.behavioral.visitor.example;

public class HauntedHouse implements Attraction{

    private int price = 40;

    public int getPrice() {
        return price;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitHauntedHouse(this);
    }

    public String getName(){
        return "HauntedHouse attraction";
    }
}
