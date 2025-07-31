package patterns.behavioral.state.doors;

public class Closing implements State{

    private AutomaticDoor door;
    private String name;


    public Closing(AutomaticDoor door)  {
        this.door = door;
        this.name = "Cerrandose";

        new Thread(this::afterClose).start();
    }

    private void afterClose()  {
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Error en la espera");
            return;
        }

        System.out.println("La puerta se está cerrando.");
        this.door.setState(new Closed(this.door));
    }

    @Override
    public void open() throws InterruptedException {
        System.out.println("Detectando movimiento. Abriendo la puerta nuevamente...");
        this.door.setState(new Opening(this.door));
    }

    @Override
    public void close() {
        System.out.println("La puerta se ha cerrado.");
        this.door.setState(new Closed(this.door));
    }

    @Override
    public String getName() {
        return this.name;
    }
}
