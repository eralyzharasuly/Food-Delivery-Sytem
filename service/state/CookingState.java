package service.state;

import domain.OrderStatus;
import service.OrderService;

import java.util.Random;

public class CookingState implements OrderState{
    Random random = new Random();
    int x;

    @Override
    public void handle(OrderService order) {
        order.setStatus(OrderStatus.COOKING);

        x = random.nextInt(21) + 10;
        System.out.println(order.getStatus().getDescription() + x + " минут");
        try {
            Thread.sleep(x*1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        order.setState(new ReadyState());
    }
}

