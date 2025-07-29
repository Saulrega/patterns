package patterns.structural.flyweight.example;

import java.util.HashMap;

public class LocationFactory {

    private HashMap<String, LocationIcon> icons = new HashMap<>();


    public LocationIcon getLocationIcon(String type){
        if (!this.icons.containsKey(type)){
            System.out.println("Creando una nueva instancia del icono de " + type);
            String iconImage = "imagen_de_" + type.toLowerCase() + ".png";
            this.icons.put(type, new LocationIcon(type, iconImage));
        }

        return this.icons.get(type);
    }

}
