package patterns.messaging.partitionedchannel;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class PartitionedChannel {
    private final BlockingQueue<Message>[] partitions;

    @SuppressWarnings("unchecked")
    public PartitionedChannel(int numPartitions) {
        partitions = new LinkedBlockingQueue[numPartitions];
        for (int i = 0; i < numPartitions; i++) {
            partitions[i] = new LinkedBlockingQueue<>();
        }
    }

    public void send(Message message) {
        int partition = Math.abs(message.getKey().hashCode() % partitions.length);
        partitions[partition].offer(message);
    }

    public BlockingQueue<Message>[] getPartitions() {
        return partitions;
    }
}
