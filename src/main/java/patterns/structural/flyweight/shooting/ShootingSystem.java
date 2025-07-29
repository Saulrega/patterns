package patterns.structural.flyweight.shooting;

import java.util.ArrayList;

public class ShootingSystem {

    private ArrayList<Bullet> bullets = new ArrayList<>();
    private BulletTypeFactory factory;

    public ShootingSystem(BulletTypeFactory factory) {
        this.factory = factory;
    }

    public void shoot(
            int x,
            int y,
            int direction,
            String type,
            int damage,
            String color
    ){
        BulletType bulletType = this.factory.getBulletType(type, damage, color);
        Bullet bullet = new Bullet(x, y, direction, bulletType);
        this.bullets.add(bullet);
        bullet.display();
    }

    public int getBulletCount() {
        return this.bullets.size();
    }

}
