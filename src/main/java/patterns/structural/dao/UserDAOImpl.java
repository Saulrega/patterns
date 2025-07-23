package patterns.structural.dao;

import java.util.*;

public class UserDAOImpl implements UserDAO {
    private final Map<Integer, User> db = new HashMap<>();

    @Override
    public User getById(int id) {
        return db.get(id);
    }

    @Override
    public List<User> getAll() {
        return new ArrayList<>(db.values());
    }

    @Override
    public void save(User user) {
        db.put(user.getId(), user);
    }

    @Override
    public void update(User user) {
        db.put(user.getId(), user);
    }

    @Override
    public void delete(int id) {
        db.remove(id);
    }
}
