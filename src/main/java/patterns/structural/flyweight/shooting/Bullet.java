package patterns.structural.flyweight.shooting;

public class Bullet {

    private int X;
    private int Y;
    private int direction;
    private BulletType bulletType;

    public Bullet(int x, int y, int direction, BulletType bulletType) {
        X = x;
        Y = y;
        this.direction = direction;
        this.bulletType = bulletType;
    }

    public void display(){
        System.out.println("Bala del tipo: " + this.bulletType.getName() + "\n" +
                "Cordenadas: " + this.X + ", " + this.Y + "\n" +
                "Direccion: " + this.direction + "\n" +
                "Daño: " + this.bulletType.getDamage() + "\n" +
                "Color: " + this.bulletType.getColor() + "\n"
        );
    }
}
