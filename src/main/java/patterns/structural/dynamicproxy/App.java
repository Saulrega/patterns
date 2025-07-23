package patterns.structural.dynamicproxy;

import java.lang.reflect.Proxy;

public class App {
    public static void main(String[] args) {
        RealService real = new RealService();
        Service proxy = (Service) Proxy.newProxyInstance(
                Service.class.getClassLoader(),
                new Class[]{Service.class},
                new LoggingHandler(real)
        );

        proxy.performTask("Backup de base de datos");
    }
}
