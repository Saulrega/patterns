package patterns.data_access.tablemodule;

public class App {
    public static void main(String[] args) {
        EmpleadoTableModule modulo = new EmpleadoTableModule();

        modulo.agregarEmpleado(new Empleado(1, "Carlos", 2500));
        modulo.agregarEmpleado(new Empleado(2, "Ana", 3100));
        modulo.agregarEmpleado(new Empleado(3, "Lucía", 1900));

        System.out.println("Todos los empleados:");
        modulo.obtenerTodos().forEach(System.out::println);

        System.out.println("\nEmpleados con salario mayor a 2000:");
        modulo.empleadosConSalarioMayorA(2000).forEach(System.out::println);

        System.out.println("\nSalario total: " + modulo.calcularSalarioTotal());
    }
}

