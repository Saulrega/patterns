package patterns.structural.crtp;

public class AdminBuilder extends FluentBase<AdminBuilder> {
    private String role;

    public AdminBuilder withRole(String role) {
        this.role = role;
        return this;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("Rol: " + role);
    }
}
