package patterns.behavioral.state.example;


public class DispensingProduct implements State {

    private String name = "Despachando Producto";
    private final VendingMachine vendingMachine;


    public DispensingProduct(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertMoney() {
        System.out.println("Por favor espera a que se entregue el producto seleccionado.");

    }

    @Override
    public void selectProduct() {
        System.out.println("Por favor espera a que se entregue el producto seleccionado.");
    }

    @Override
    public void dispenseProduct() {
        System.out.println("Prodcuto despachado.");
        this.vendingMachine.setState(new WaitingForMoney(this.vendingMachine));
    }

    @Override
    public String getName() {
        return this.name;
    }
}
