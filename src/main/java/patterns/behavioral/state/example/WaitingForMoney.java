package patterns.behavioral.state.example;

public class WaitingForMoney implements State{

    private String name = "Esperando dinero";
    private final VendingMachine vendingMachine;


    public WaitingForMoney(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertMoney() {
        System.out.println("Dinero insertado: Ahora puedes seleccionar un producto");

        this.vendingMachine.setState(new SelectingProduct(this.vendingMachine));
    }

    @Override
    public void selectProduct() {
        System.out.println("Primero debes de insertar dinero.");
    }

    @Override
    public void dispenseProduct() {
        System.out.println("Primero debes de insertar dinero.");
    }

    @Override
    public String getName() {
        return this.name;
    }
}
