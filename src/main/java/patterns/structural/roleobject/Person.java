package patterns.structural.roleobject;

import java.util.HashMap;
import java.util.Map;

public class Person {
    private final String name;
    private final Map<Class<? extends Role>, Role> roles = new HashMap<>();

    public Person(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    public <T extends Role> void assignRole(Class<T> roleType, T role) {
        roles.put(roleType, role);
    }

    public <T extends Role> T getRole(Class<T> roleType) {
        return roleType.cast(roles.get(roleType));
    }

    public void actAs(Class<? extends Role> roleType) {
        Role role = roles.get(roleType);
        if (role != null) {
            role.act();
        } else {
            System.out.println(name + " no tiene el rol: " + roleType.getSimpleName());
        }
    }
}
