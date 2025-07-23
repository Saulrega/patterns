package patterns.structural.dao;

import java.util.List;

public interface UserDAO {
    User getById(int id);
    List<User> getAll();
    void save(User user);
    void update(User user);
    void delete(int id);
}
