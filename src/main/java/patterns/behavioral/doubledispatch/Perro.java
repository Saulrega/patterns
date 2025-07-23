package patterns.behavioral.doubledispatch;

public class Perro implements Animal {
    @Override
    public void aceptar(Visitante visitante) {
        visitante.visitarPerro(this);
    }

    public void ladrar() {
        System.out.println("🐶 ¡Guau!");
    }
}
