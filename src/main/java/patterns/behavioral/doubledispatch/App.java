package patterns.behavioral.doubledispatch;

public class App {
    public static void main(String[] args) {
        Animal[] animales = { new Perro(), new Gato() };
        Veterinario veterinario = new Veterinario();

        for (Animal animal : animales) {
            animal.aceptar(veterinario);
        }
    }
}

