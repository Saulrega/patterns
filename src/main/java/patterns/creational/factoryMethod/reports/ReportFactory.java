package patterns.creational.factoryMethod.reports;

public abstract class ReportFactory {
    protected abstract Report createReport();

    public void generateReport() {
        Report report = this.createReport();
        report.generate();
    }
}
