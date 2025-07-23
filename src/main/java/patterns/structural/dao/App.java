package patterns.structural.dao;

public class App {
    public static void main(String[] args) {
        UserDAO userDao = new UserDAOImpl();

        userDao.save(new User(1, "Carlos"));
        userDao.save(new User(2, "Lucía"));

        System.out.println("Todos los usuarios:");
        userDao.getAll().forEach(System.out::println);

        System.out.println("Actualizar usuario 1:");
        userDao.update(new User(1, "Carlos R."));
        System.out.println(userDao.getById(1));

        userDao.delete(2);
        System.out.println("Después de borrar el usuario 2:");
        userDao.getAll().forEach(System.out::println);
    }
}
