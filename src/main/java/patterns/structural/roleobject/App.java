package patterns.structural.roleobject;

public class App {
    public static void main(String[] args) {
        Person lucia = new Person("Lucía");

        lucia.assignRole(CustomerRole.class, new CustomerRole());
        lucia.assignRole(EmployeeRole.class, new EmployeeRole());

        System.out.println(lucia.getName() + " actuando en diferentes roles:");
        lucia.actAs(CustomerRole.class);
        lucia.actAs(EmployeeRole.class);
    }
}
