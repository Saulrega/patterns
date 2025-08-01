package patterns.behavioral.visitor.example;

public class FerrisWheel implements Attraction{

    private int price = 30;

    public int getPrice() {
        return price;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitFerrisWheel(this);
    }

    public String getName(){
        return "FerrisWheel attraction";
    }
}
