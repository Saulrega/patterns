package patterns.creational.factoryMethod.reports;

public class SalesReportFactory extends ReportFactory{
    @Override
    protected Report createReport() {
        return new SalesReport();
    }
}
