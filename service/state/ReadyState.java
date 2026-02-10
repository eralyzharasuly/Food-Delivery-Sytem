package service.state;

import domain.OrderStatus;
import service.OrderService;

public class ReadyState implements OrderState{
    @Override
    public void handle(OrderService order) {
        order.setStatus(OrderStatus.READY);

        System.out.println(order.getStatus().getDescription());
        try {
            Thread.sleep(6 * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        order.setState(new Picked_UpState());
    }
}

