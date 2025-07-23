package patterns.behavioral.doubledispatch;

public class Gato implements Animal {
    @Override
    public void aceptar(Visitante visitante) {
        visitante.visitarGato(this);
    }

    public void maullar() {
        System.out.println("🐱 ¡Miau!");
    }
}

