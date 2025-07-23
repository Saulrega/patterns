package patterns.concurrency.halfsynchHalfasync;

public class App {
    public static void main(String[] args) throws InterruptedException {
        HalfSyncHalfAsyncServer server = new HalfSyncHalfAsyncServer();
        server.start();

        Thread.sleep(5000); // dejamos correr 5 seg
        server.shutdown();
    }
}
