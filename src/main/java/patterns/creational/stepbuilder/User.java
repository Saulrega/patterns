package patterns.creational.stepbuilder;

public class User {
    private final String name;
    private final int age;
    private final String email;

    private User(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    // Getters...

    public void print() {
        System.out.println(name + " (" + age + ") - " + email);
    }

    public static NameStep builder() {
        return new Builder();
    }

    // Paso 1
    public interface NameStep {
        AgeStep name(String name);
    }

    // Paso 2
    public interface AgeStep {
        EmailStep age(int age);
    }

    // Paso 3
    public interface EmailStep {
        BuildStep email(String email);
    }

    // Paso final
    public interface BuildStep {
        User build();
    }

    // Implementación interna
    private static class Builder implements NameStep, AgeStep, EmailStep, BuildStep {
        private String name;
        private int age;
        private String email;

        public AgeStep name(String name) {
            this.name = name;
            return this;
        }

        public EmailStep age(int age) {
            this.age = age;
            return this;
        }

        public BuildStep email(String email) {
            this.email = email;
            return this;
        }

        public User build() {
            return new User(name, age, email);
        }
    }
}
