package app;

import repository.ListOfCustomers;
import service.CustomerService;

public class Main {

    public static void main(String[] args) {
        UI order = new UI(new CustomerService(new ListOfCustomers()));
        order.start();
    }
}


