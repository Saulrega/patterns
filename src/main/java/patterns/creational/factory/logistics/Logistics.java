package patterns.creational.factory.logistics;

import patterns.creational.factory.transport.Transport;

public abstract class Logistics {
    public void planDelivery() {
        Transport transport = createTransport();
        transport.deliver();
    }

    protected abstract Transport createTransport();
}
