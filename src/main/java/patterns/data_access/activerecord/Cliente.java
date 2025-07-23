package patterns.data_access.activerecord;

import java.util.HashMap;
import java.util.Map;

public class Cliente {
    private static final Map<Integer, Cliente> tablaSimulada = new HashMap<>();
    private static int secuencia = 1;

    private int id;
    private String nombre;
    private String correo;

    public Cliente(String nombre, String correo) {
        this.id = secuencia++;
        this.nombre = nombre;
        this.correo = correo;
    }

    // Acceso a datos (Active Record)
    public void save() {
        tablaSimulada.put(this.id, this);
        System.out.println("Cliente guardado: " + this);
    }

    public void delete() {
        tablaSimulada.remove(this.id);
        System.out.println("Cliente eliminado: " + this);
    }

    public static Cliente findById(int id) {
        return tablaSimulada.get(id);
    }

    public static Map<Integer, Cliente> findAll() {
        return tablaSimulada;
    }

    // Getters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }

    @Override
    public String toString() {
        return "Cliente{id=" + id + ", nombre='" + nombre + "', correo='" + correo + "'}";
    }
}

