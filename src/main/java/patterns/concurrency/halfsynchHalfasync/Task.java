package patterns.concurrency.halfsynchHalfasync;

public class Task {
    private final String data;

    public Task(String data) {
        this.data = data;
    }

    public String getData() {
        return data;
    }
}
