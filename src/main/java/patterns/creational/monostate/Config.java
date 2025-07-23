package patterns.creational.monostate;

public class Config {
    private static String environment = "dev";
    private static String appName = "MonostateApp";

    public void setEnvironment(String env) {
        environment = env;
    }

    public String getEnvironment() {
        return environment;
    }

    public void setAppName(String name) {
        appName = name;
    }

    public String getAppName() {
        return appName;
    }
}
