package patterns.concurrency.leaderelection;

import java.util.concurrent.atomic.AtomicBoolean;

public class LeaderElectionService {
    private final AtomicBoolean hasLeader = new AtomicBoolean(false);

    public boolean tryBecomeLeader(String threadName) {
        boolean success = hasLeader.compareAndSet(false, true);
        if (success) {
            System.out.println(threadName + " se convirtió en líder.");
        } else {
            System.out.println(threadName + " detectó que ya hay un líder.");
        }
        return success;
    }

    public void resign(String threadName) {
        hasLeader.set(false);
        System.out.println(threadName + " renunció como líder.");
    }
}
