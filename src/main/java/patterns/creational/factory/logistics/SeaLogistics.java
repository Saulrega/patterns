package patterns.creational.factory.logistics;

import patterns.creational.factory.transport.Ship;
import patterns.creational.factory.transport.Transport;

public class SeaLogistics extends Logistics {
    @Override
    protected Transport createTransport() {
        return new Ship();
    }
}
