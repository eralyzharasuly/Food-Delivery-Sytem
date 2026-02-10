package service.factory;

public class PayFactory {

    public static Pay create(int choice) {

        if (choice == 1) {
            return new PayByCard();
        } else{
            return new PayByCash();
        }

    }
}