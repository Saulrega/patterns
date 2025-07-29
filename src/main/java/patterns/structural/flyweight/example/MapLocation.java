package patterns.structural.flyweight.example;

public class MapLocation {

    private Coordinates coordinates;
    private LocationIcon icon;

    public MapLocation(Coordinates coordinates, LocationIcon icon) {
        this.coordinates = coordinates;
        this.icon = icon;
    }

    public void display(){
        this.icon.display(this.coordinates);
    }
}
