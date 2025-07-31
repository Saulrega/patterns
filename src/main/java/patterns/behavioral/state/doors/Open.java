package patterns.behavioral.state.doors;

public class Open implements State{

    private AutomaticDoor door;
    private String name;


    public Open(AutomaticDoor door) {
        this.door = door;
        this.name = "Abierta";
    }

    @Override
    public void open() {
        System.out.println("La puerta ya está abierta.");
    }

    @Override
    public void close() throws InterruptedException {
        System.out.println("Cerrando la puerta...");
        this.door.setState(new Closing(this.door));
    }

    @Override
    public String getName() {
        return this.name;
    }
}
