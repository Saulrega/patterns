package patterns.behavioral.collectingparameter;

public class App {
    public static void main(String[] args) {
        Departamento root = new Departamento("Head Office");
        root.agregarEmpleado(new Empleado("Ana", 3000));
        root.agregarEmpleado(new Empleado("Luis", 2800));

        Departamento subDepto = new Departamento("Marketing");
        subDepto.agregarEmpleado(new Empleado("Sofía", 2200));
        subDepto.agregarEmpleado(new Empleado("Carlos", 2100));
        root.agregarSubDepartamento(subDepto);

        RecolectorSalarios recolector = new RecolectorSalarios();
        double total = recolector.calcularTotal(root);

        System.out.println("💰 Salario total en la empresa: $" + total);
    }
}
