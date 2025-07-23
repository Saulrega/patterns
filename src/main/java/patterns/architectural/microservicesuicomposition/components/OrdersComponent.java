package patterns.architectural.microservicesuicomposition.components;

import patterns.architectural.microservicesuicomposition.services.OrderService;

public class OrdersComponent {
    private final OrderService orderService;

    public OrdersComponent(OrderService orderService) {
        this.orderService = orderService;
    }

    public String render() {
        return orderService.getOrderSummary();
    }
}
