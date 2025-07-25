package patterns.creational.singleton;

public class DragonBalls {
    private static DragonBalls instance;
    private int ballsCollected;

    private DragonBalls() {
        this.ballsCollected = 0;
    }

    public static DragonBalls getInstance() {
        if (DragonBalls.instance == null){
            System.out.println("Las esferas del dragón han sido creadas");
            DragonBalls.instance = new DragonBalls();
        }
        return instance;
    }

    public void collectBall(){
        if (this.ballsCollected <7){
            this.ballsCollected++;
            System.out.println("Esfera recolectada. Total de esferas: " + this.ballsCollected);
            return;
        }
        System.out.println("Ya se han recolectado todas las 7 esferas del Dragón");
    }

   public void summonShenlong(){
        if (this.ballsCollected == 7){
            System.out.println("Shenlong ha sido invocado. Pide tu deseo");
            this.ballsCollected = 0;
            return;
        }
       System.out.println("Aún faltan " + (7 - this.ballsCollected ) + " esferas para invocar a Shenlong");
   }
}
