package service;

import domain.OrderStatus;
import service.factory.Pay;
import service.state.CookingState;
import service.state.OrderState;

public class OrderService {

    private String adress;
    private Pay paymethod;
    private int price;
    private String restaurantName;
    private OrderStatus status;
    private OrderState state;

    public OrderService(String adress, Pay paymethod, String restaurantName, int price){
        this.adress = adress;
        this.paymethod =paymethod;
        this.price = price;
        this.restaurantName = restaurantName;
        this.status = OrderStatus.COOKING;
        this.state = new CookingState();
    }

    public void nextState() {
        state.handle(this);
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public String getPaymethod(){
        return paymethod.paid();
    }

    public String getAdress(){
        return adress;
    }

    public String toString(){
        return "Ресторан: " + restaurantName +
                "Сумма: " + price;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public OrderStatus getStatus() {
        return status;
    }

}

