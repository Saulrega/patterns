package patterns.messaging.idempotentconsumer;

public class OrderMessage {
    private final String orderId;
    private final String content;

    public OrderMessage(String orderId, String content) {
        this.orderId = orderId;
        this.content = content;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getContent() {
        return content;
    }
}
