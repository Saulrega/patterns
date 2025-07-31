package patterns.behavioral.state.doors;

public class AutomaticDoor {

    private State state;

    public AutomaticDoor() {
        this.state = new Closed(this);
    }

    public void setState(State state) {
        this.state = state;
        System.out.println("Estado cambiado a: " + state.getName());
    }

    public void open() throws InterruptedException {
        this.state.open();
    }

    public void close() throws InterruptedException {
        this.state.close();
    }

    public String getStateName() {
        return this.state.getName();
    }

}
