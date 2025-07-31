package patterns.behavioral.state.doors;

public class Opening implements State{

    private AutomaticDoor door;
    private String name;

    public Opening(AutomaticDoor door)  {
        this.door = door;
        this.name = "Abriendose";

        new Thread(this::afterOpen).start();
    }

    private void afterOpen()  {
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Error en la espera");
            return;
        }

        System.out.println("La puerta se ha abierto.");
        this.door.setState(new Open(this.door));
    }

    @Override
    public void open() {
        System.out.println("La puerta ya se está abriendo.");
    }

    @Override
    public void close() {
        System.out.println("La puerta no puede cerrarse mientras se abre.");
    }

    @Override
    public String getName() {
        return this.name;
    }
}
