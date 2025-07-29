package patterns.structural.flyweight.shooting;

import java.util.HashMap;

public class BulletTypeFactory {

    private HashMap<String, BulletType> bulletTypes = new HashMap<>();

    public BulletType getBulletType(String name, int damage, String color){
        String id = name + "-" + damage + "-" + color;

        if (!bulletTypes.containsKey(id)){
            System.out.println("Se registra nuevo tipo de bala");
            bulletTypes.put(id, new BulletType(name , damage, color));
        }

        return  bulletTypes.get(id);
    }

}
