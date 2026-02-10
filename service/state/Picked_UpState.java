package service.state;

import domain.Courier;
import domain.OrderStatus;
import repository.CourierRepositry;
import repository.ListOfCouriers;
import service.OrderService;

import java.util.Random;

public class Picked_UpState implements OrderState{
    @Override
    public void handle(OrderService order) {
        order.setStatus(OrderStatus.PICKED_UP);

        Random random = new Random();
        int x;
        CourierRepositry repositry = new ListOfCouriers();

        Courier courier = repositry.findFreeCourier();
        x = random.nextInt(31) + 20;
        System.out.println("Курьер " + courier.getName() + " " + order.getStatus().getDescription() + x + " минут");
        try {
            Thread.sleep(x*1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        order.setState(new DelieveredState());
    }
}

