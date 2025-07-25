package patterns.creational.singleton;

public class DatabaseConnection {
    private static DatabaseConnection instance;
    private boolean state = false;

    private DatabaseConnection() {
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) instance = new DatabaseConnection();
        return instance;
    }

    public void connect(){
        if (this.state) {
            System.out.println("Ya se encuentra conectado a la base de datos");
            return;
        }
        this.state = true;
        System.out.println("Se conecta a la base de datos");
    }

    public void disconnect(){
        if (!this.state) {
            System.out.println("No hay conexion activa");
            return;
        }
        this.state = false;
        System.out.println("Se desconecta a la base de datos");
    }


}
