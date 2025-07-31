package patterns.behavioral.state.example;

public class VendingMachine {

    private State state;

    public VendingMachine() {
        this.state = new WaitingForMoney(this);
    }

    public void insertMoney(){
        state.insertMoney();
    }

    public void selectProduct(){
        state.selectProduct();
    }
    public void dispenseProduct(){
        state.dispenseProduct();
    }

    public String getStateName(){
        return this.state.getName();
    }

    public void setState(State newState) {
        System.out.println("El estado cambió a: " + newState.getName());
        this.state = newState;
    }
}
