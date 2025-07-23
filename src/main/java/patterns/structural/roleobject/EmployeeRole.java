package patterns.structural.roleobject;

public class EmployeeRole implements Role {
    @Override
    public void act() {
        System.out.println("Atendiendo clientes como empleado.");
    }
}
