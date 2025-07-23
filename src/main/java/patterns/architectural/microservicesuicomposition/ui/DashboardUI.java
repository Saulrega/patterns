package patterns.architectural.microservicesuicomposition.ui;

import patterns.architectural.microservicesuicomposition.components.*;

public class DashboardUI {
    private final UserComponent userComponent;
    private final OrdersComponent ordersComponent;

    public DashboardUI(UserComponent userComponent, OrdersComponent ordersComponent) {
        this.userComponent = userComponent;
        this.ordersComponent = ordersComponent;
    }

    public void render() {
        System.out.println("📊 Dashboard:\n");
        System.out.println(userComponent.render());
        System.out.println(ordersComponent.render());
    }
}
