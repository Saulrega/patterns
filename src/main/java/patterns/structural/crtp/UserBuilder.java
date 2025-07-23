package patterns.structural.crtp;

public class UserBuilder extends FluentBase<UserBuilder> {
    private int age;

    public UserBuilder withAge(int age) {
        this.age = age;
        return this;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("Edad: " + age);
    }
}
