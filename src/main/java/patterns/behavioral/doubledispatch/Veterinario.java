package patterns.behavioral.doubledispatch;

public class Veterinario implements Visitante {

    @Override
    public void visitarPerro(Perro perro) {
        System.out.println("👨‍⚕️ Revisando al perro.");
        perro.ladrar();
    }

    @Override
    public void visitarGato(Gato gato) {
        System.out.println("👨‍⚕️ Revisando al gato.");
        gato.maullar();
    }
}

