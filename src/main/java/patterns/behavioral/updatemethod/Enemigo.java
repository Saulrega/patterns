package patterns.behavioral.updatemethod;

public class Enemigo implements Entidad {
    private int posicion = 0;

    @Override
    public void update() {
        posicion += 2;
        System.out.println("👾 Enemigo avanza a posición: " + posicion);
    }
}

