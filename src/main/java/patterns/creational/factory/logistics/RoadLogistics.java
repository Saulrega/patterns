package patterns.creational.factory.logistics;

import patterns.creational.factory.transport.Transport;
import patterns.creational.factory.transport.Truck;

public class RoadLogistics extends Logistics {
    @Override
    protected Transport createTransport() {
        return new Truck();
    }
}
