package patterns.behavioral.state.example;

public class SelectingProduct implements State{

    private String name = "Seleccionando Producto";
    private final VendingMachine vendingMachine;


    public SelectingProduct(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertMoney() {
        System.out.println("Por favor seleccione un producto - dinero ya insertado");

    }

    @Override
    public void selectProduct() {
        System.out.println("Producto seleccionado, espere a que se despache.");
        this.vendingMachine.setState(new DispensingProduct(this.vendingMachine));
    }

    @Override
    public void dispenseProduct() {
        System.out.println("Selecciona un producto antes de despacharlo.");
    }

    @Override
    public String getName() {
        return this.name;
    }
}

