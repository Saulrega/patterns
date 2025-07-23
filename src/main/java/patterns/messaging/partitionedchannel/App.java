package patterns.messaging.partitionedchannel;

import java.util.concurrent.BlockingQueue;

public class App {
    public static void main(String[] args) throws InterruptedException {
        PartitionedChannel channel = new PartitionedChannel(2); // 2 particiones
        BlockingQueue<Message>[] queues = channel.getPartitions();

        // Workers: uno por partición
        Worker w1 = new Worker("Worker-1", queues[0]);
        Worker w2 = new Worker("Worker-2", queues[1]);
        w1.start();
        w2.start();

        // Envía mensajes
        channel.send(new Message("cliente1", "Pedido 1"));
        channel.send(new Message("cliente2", "Pedido 1"));
        channel.send(new Message("cliente1", "Pedido 2"));
        channel.send(new Message("cliente2", "Pedido 2"));
        channel.send(new Message("cliente3", "Pedido 1"));

        Thread.sleep(3000);
        w1.interrupt();
        w2.interrupt();
    }
}
