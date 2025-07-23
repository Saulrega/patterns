package patterns.creational.factory;

import patterns.creational.factory.logistics.Logistics;
import patterns.creational.factory.logistics.RoadLogistics;
import patterns.creational.factory.logistics.SeaLogistics;

public class App {
    public static void main(String[] args) {
        Logistics roadLogistics = new RoadLogistics();
        roadLogistics.planDelivery();

        Logistics seaLogistics = new SeaLogistics();
        seaLogistics.planDelivery();
    }
}
