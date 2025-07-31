package patterns.behavioral.state.doors;

public class Closed implements State{

    private AutomaticDoor door;
    private String name;

    public Closed(AutomaticDoor door) {
        this.door = door;
        this.name = "Cerrada";
    }

    @Override
    public void open() throws InterruptedException {
        System.out.println("Abriendo la puerta...");
        door.setState(new Opening(this.door));
    }

    @Override
    public void close() {
        System.out.println("La puerta ya está cerrada.");
    }

    @Override
    public String getName() {
        return this.name;
    }
}
