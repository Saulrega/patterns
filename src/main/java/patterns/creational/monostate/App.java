package patterns.creational.monostate;

public class App {
    public static void main(String[] args) {
        Config config1 = new Config();
        Config config2 = new Config();

        config1.setEnvironment("production");
        config2.setAppName("MySuperApp");

        System.out.println("Config1: " + config1.getEnvironment() + ", " + config1.getAppName());
        System.out.println("Config2: " + config2.getEnvironment() + ", " + config2.getAppName());
    }
}
