package patterns.data_access.sharding;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        Shard shard1 = new Shard("Shard-1");
        Shard shard2 = new Shard("Shard-2");

        ShardManager manager = new ShardManager(Arrays.asList(shard1, shard2));

        Cliente c1 = new Cliente(1, "Ana");
        Cliente c2 = new Cliente(2, "Luis");
        Cliente c3 = new Cliente(3, "Lucía");

        manager.guardar(c1);
        manager.guardar(c2);
        manager.guardar(c3);

        System.out.println("Consulta: " + manager.obtener(2));
    }
}

