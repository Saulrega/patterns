package patterns.architectural.microservicesuicomposition.app;

import patterns.architectural.microservicesuicomposition.components.*;
import patterns.architectural.microservicesuicomposition.services.*;
import patterns.architectural.microservicesuicomposition.ui.DashboardUI;

public class App {
    public static void main(String[] args) {
        var userService = new UserService();
        var orderService = new OrderService();

        var userComponent = new UserComponent(userService);
        var ordersComponent = new OrdersComponent(orderService);

        var dashboard = new DashboardUI(userComponent, ordersComponent);

        dashboard.render();
    }
}
