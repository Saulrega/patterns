package patterns.testing.servicestub;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderProcessorTest {

    @Test
    public void testProcessOrder_Success() {
        PaymentService paymentStub = new PaymentServiceStub();
        OrderProcessor processor = new OrderProcessor(paymentStub);

        boolean result = processor.processOrder("1234-5678-9012-3456", 100.0);

        assertTrue(result);
    }
}
