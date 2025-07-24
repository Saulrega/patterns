package patterns.creational.factoryMethod.reports;

public class InventoryReportFactory extends ReportFactory{
    @Override
    protected Report createReport() {
        return new InventoryReport();
    }
}
