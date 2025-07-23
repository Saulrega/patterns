package patterns.structural.crtp;

public class FluentBase<T extends FluentBase<T>> {
    protected String name;

    @SuppressWarnings("unchecked")
    public T withName(String name) {
        this.name = name;
        return (T) this;
    }

    public void print() {
        System.out.println("Nombre: " + name);
    }
}
