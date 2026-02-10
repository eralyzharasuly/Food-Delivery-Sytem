package service.state;

import domain.OrderStatus;
import service.OrderService;

import java.util.Scanner;

public class DelieveredState implements OrderState{
    private Scanner scan = new Scanner(System.in);

    @Override
    public void handle(OrderService order) {
        order.setStatus(OrderStatus.DELIVERED);

        System.out.println(order.getStatus().getDescription() + order.getAdress() + "\nОцените работу курьера от 1 до 5");
        int grade = scan.nextInt();
        System.out.println("Спасиба за оценку");
    }
}

