package patterns.structural.exceptionalcase;

import java.util.HashMap;
import java.util.Map;

public class UserService {
    private final Map<Integer, User> db = new HashMap<>();

    public void addUser(User user) {
        db.put(user.getId(), user);
    }

    public User getUserById(int id) {
        User user = db.get(id);
        if (user == null) {
            throw new UserNotFoundException("Usuario con id " + id + " no encontrado");
        }
        return user;
    }
}
