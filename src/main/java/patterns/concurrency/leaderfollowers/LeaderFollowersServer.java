package patterns.concurrency.leaderfollowers;

import java.util.ArrayList;
import java.util.List;

public class LeaderFollowersServer {
    private final List<Thread> followers = new ArrayList<>();
    private volatile Thread leader;

    public void start(int numThreads) {
        for (int i = 0; i < numThreads; i++) {
            Thread t = new Thread(this::run);
            followers.add(t);
            t.start();
        }
    }

    private synchronized void promoteToLeader(Thread candidate) {
        if (leader == null) {
            leader = candidate;
            notifyAll();
        }
    }

    private synchronized void waitForLeadership(Thread current) {
        while (leader != current) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private void run() {
        Thread current = Thread.currentThread();
        promoteToLeader(current);

        while (true) {
            waitForLeadership(current);

            // Simula espera de evento
            try {
                System.out.println("[Leader] " + current.getName() + " esperando evento...");
                Thread.sleep(500); // simula llegada de evento
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            // Promueve un follower a líder antes de procesar
            synchronized (this) {
                for (Thread follower : followers) {
                    if (follower != current && follower.isAlive()) {
                        leader = follower;
                        notifyAll();
                        break;
                    }
                }
            }

            // Procesa evento
            System.out.println("[Leader] " + current.getName() + " procesando evento...");

            try {
                Thread.sleep(1000); // simula procesamiento
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
