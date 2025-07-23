package patterns.creational.factoryKit.factory;

import patterns.creational.factoryKit.model.Weapon;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Supplier;

public class WeaponFactory {

    private final Map<WeaponType, Supplier<Weapon>> factory = new EnumMap<>(WeaponType.class);

    public void register(WeaponType type, Supplier<Weapon> supplier) {
        factory.put(type, supplier);
    }

    public Weapon create(WeaponType type) {
        Supplier<Weapon> supplier = factory.get(type);
        if (supplier != null) {
            return supplier.get();
        }
        throw new IllegalArgumentException("Weapon type not registered: " + type);
    }
}
