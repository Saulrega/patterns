package patterns.behavioral.mediator.airport;

public class Airplane implements Component{

    private final String id;
    private final Mediator controlTower;

    public Airplane(String id, Mediator controlTower) {
        this.id = id;
        this.controlTower = controlTower;

        this.controlTower.registerComponent(this);
    }

    @Override
    public String getId() {
        return id;
    }

    public void requestIn(){
        System.out.println("\n" + this.id + " solicita permiso de aterrizaje");
        controlTower.requestIn(this);
    }

    public void requestOff(){
        System.out.println("\n" +this.id + " solicita permiso de despegue");
        controlTower.requestOff(this);
    }

    @Override
    public void receiveMessage(Component sender, String message) {
        System.out.println( this.id + " recibe mensaje de " + sender.getId() + ": " + message);
    }
}
