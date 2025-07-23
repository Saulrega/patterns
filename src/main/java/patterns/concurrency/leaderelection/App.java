package patterns.concurrency.leaderelection;

public class App {
    public static void main(String[] args) {
        LeaderElectionService electionService = new LeaderElectionService();

        Runnable node = () -> {
            String name = Thread.currentThread().getName();
            while (true) {
                if (electionService.tryBecomeLeader(name)) {
                    try {
                        // Simula trabajo del líder
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        electionService.resign(name);
                    }
                }
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        for (int i = 0; i < 3; i++) {
            new Thread(node, "Nodo-" + i).start();
        }
    }
}
