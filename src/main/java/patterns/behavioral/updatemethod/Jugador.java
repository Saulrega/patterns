package patterns.behavioral.updatemethod;

public class Jugador implements Entidad {
    private int energia = 100;

    @Override
    public void update() {
        energia--;
        System.out.println("🧍 Jugador actualiza energía: " + energia);
    }
}

