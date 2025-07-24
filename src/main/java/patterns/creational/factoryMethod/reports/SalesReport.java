package patterns.creational.factoryMethod.reports;

public class SalesReport implements Report{
    @Override
    public void generate() {
        System.out.println("Generando reporte de ventas");
    }
}
