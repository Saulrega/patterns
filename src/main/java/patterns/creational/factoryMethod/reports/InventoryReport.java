package patterns.creational.factoryMethod.reports;

public class InventoryReport implements Report{
    @Override
    public void generate() {
        System.out.println("Generando reporte de inventario");
    }
}
