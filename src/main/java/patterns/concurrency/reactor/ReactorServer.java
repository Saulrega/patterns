package patterns.concurrency.reactor;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.util.Iterator;

public class ReactorServer {
    private final Selector selector;
    private final ServerSocketChannel serverChannel;

    public ReactorServer(int port) throws IOException {
        selector = Selector.open();
        serverChannel = ServerSocketChannel.open();
        serverChannel.bind(new InetSocketAddress(port));
        serverChannel.configureBlocking(false);
        serverChannel.register(selector, SelectionKey.OP_ACCEPT);
    }

    public void run() throws IOException {
        System.out.println("Servidor iniciado. Esperando conexiones...");
        while (true) {
            selector.select(); // espera eventos
            Iterator<SelectionKey> keys = selector.selectedKeys().iterator();
            while (keys.hasNext()) {
                SelectionKey key = keys.next();
                keys.remove();

                if (key.isAcceptable()) {
                    handleAccept();
                } else if (key.isReadable()) {
                    handleRead(key);
                }
            }
        }
    }

    private void handleAccept() throws IOException {
        SocketChannel client = serverChannel.accept();
        client.configureBlocking(false);
        client.register(selector, SelectionKey.OP_READ);
        System.out.println("Conexión aceptada: " + client.getRemoteAddress());
    }

    private void handleRead(SelectionKey key) throws IOException {
        SocketChannel client = (SocketChannel) key.channel();
        ByteBuffer buffer = ByteBuffer.allocate(256);
        int read = client.read(buffer);
        if (read == -1) {
            client.close();
            System.out.println("Conexión cerrada");
            return;
        }
        String message = new String(buffer.array()).trim();
        System.out.println("Mensaje recibido: " + message);
    }

    public static void main(String[] args) throws IOException {
        new ReactorServer(5000).run();
    }
}
