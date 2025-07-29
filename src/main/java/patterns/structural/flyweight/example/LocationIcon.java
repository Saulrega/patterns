package patterns.structural.flyweight.example;

// FlyWeight
public class LocationIcon implements Location {

    private String type;
    private String iconImage;

    public LocationIcon(String type, String iconImage) {
        this.type = type;
        this.iconImage = iconImage;
    }

    @Override
    public void display(Coordinates coordinates) {
        System.out.println("Coords: " + this.type + " en " +
                coordinates.X + ", " + coordinates.Y +
                " con incono [" + this.iconImage + "]");
    }
}
