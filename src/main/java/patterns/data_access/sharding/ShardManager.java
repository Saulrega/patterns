package patterns.data_access.sharding;

import java.util.List;

public class ShardManager {
    private final List<Shard> shards;

    public ShardManager(List<Shard> shards) {
        this.shards = shards;
    }

    private int calcularShardId(int key) {
        return key % shards.size();
    }

    public void guardar(Cliente cliente) {
        Shard shard = shards.get(calcularShardId(cliente.getId()));
        shard.guardar(cliente);
    }

    public Cliente obtener(int id) {
        Shard shard = shards.get(calcularShardId(id));
        return shard.obtener(id);
    }
}

