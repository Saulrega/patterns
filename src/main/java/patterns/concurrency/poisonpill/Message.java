package patterns.concurrency.poisonpill;

public class Message {
    private final String data;
    private final boolean poison;

    public Message(String data, boolean poison) {
        this.data = data;
        this.poison = poison;
    }

    public String getData() {
        return data;
    }

    public boolean isPoisonPill() {
        return poison;
    }
}
