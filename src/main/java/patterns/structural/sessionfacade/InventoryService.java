package patterns.structural.sessionfacade;

public class InventoryService {
    public boolean checkStock(String product, int quantity) {
        System.out.println("Chequeando stock para " + product + " x" + quantity);
        return true; // Simula siempre stock disponible
    }
}
