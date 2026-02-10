package service.state;

import service.OrderService;

public interface OrderState {
    void handle(OrderService order);
}

