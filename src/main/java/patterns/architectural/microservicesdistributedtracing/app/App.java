package patterns.architectural.microservicesdistributedtracing.app;

import patterns.architectural.microservicesdistributedtracing.services.FrontendService;

public class App {
    public static void main(String[] args) {
        FrontendService frontend = new FrontendService();
        frontend.procesarRequest();
    }
}
