package patterns.concurrency.leaderfollowers;

public class App {
    public static void main(String[] args) {
        LeaderFollowersServer server = new LeaderFollowersServer();
        server.start(3);
    }
}
