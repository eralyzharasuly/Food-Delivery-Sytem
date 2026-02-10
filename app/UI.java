package app;

import java.util.Map;
import java.util.Scanner;

import domain.*;
import service.OrderService;
import repository.LIstOfRestaurants;
import service.*;
import service.factory.Pay;
import service.factory.PayFactory;

public class UI {

    private final Scanner scan = new Scanner(System.in);
    private final CustomerService customer;
    private RestaurantService restaurantService;
    private Customer name;
    private Restaurant restaurant;
    private OrderService order;

    public UI(CustomerService customer) {
        this.customer = customer;
        this.restaurantService = new RestaurantService(new LIstOfRestaurants());
    }

    public void start(){
        while (true){

            System.out.println("1.Сделать заказ" + "\n" + "2.Показать меню" + "\n"
                    + "3.Выход" + "\n" + "Выберите пункт:");
            int choice1 = scan.nextInt();
            scan.nextLine();

            switch (choice1){
                case 1:
                    if(checking()){

                        while (true){

                            chooseRestaurant();
                            int id = scan.nextInt();
                            showMenu(id);
                            System.out.println("1.Сделать заказ\n" + "2.Назад\n" +"3.Выход");

                            int choice3 = scan.nextInt();
                            if(choice3==1){
                                scan.nextLine();

                                restaurant = restaurantService.getById(id);
                                System.out.println("Введите адрес");
                                String adress = scan.nextLine().trim();
                                int cost = doOrder(restaurant);

                                System.out.println("Общая сумма вашего заказа: " + cost + "\nВыберите спосор оплаты" +
                                        "\n1.Картой" + "\n2.Наличными");
                                int choice22 = scan.nextInt();
                                Pay payMethod = PayFactory.create(choice22);

                                order = new OrderService(adress, payMethod, restaurant.getName(), cost);
                                System.out.println(order.getPaymethod());

                                status(order);

                                exit();

                            }

                            else if (choice3==2){continue;}

                            else {
                                exit();
                                break;
                            }

                        }
                    }

                    else{return;}

                    break;

                case 2:

                    while (true){

                        chooseRestaurant();
                        int id = scan.nextInt();
                        if(id==4){
                            exit();
                        }
                        showMenu(id);
                        System.out.println("1.Назад\n" + "2.Выход\n");

                        int choice3 = scan.nextInt();
                        if(choice3==1){continue;}

                        else{
                            exit();
                            break;
                        }

                    }

                    break;

                case 3:
                    exit();
                    break;

                default:
                    System.out.println("Выберите число от 1 до 4");
            }
        }
    }

    private boolean checking(){

        String name = askName();

        if(customer.check(name)){
            this.name = new Customer(name);
            return true;
        }

        else{
            System.out.println("Такого клиента не существует, попробуйте заново");
            return false;
        }

    }

    private String askName() {
        System.out.print("Введите ваше имя: ");
        return scan.nextLine().trim();
    }

    private void chooseRestaurant(){
        System.out.println("Выберите заведение;" + "\n" + "1.Салам Бро " + "\n" +
                "2.Донер на Абайа" + "\n" + "3.Окадзаки" + "\n" + "4.Выход");
    }

    private void showMenu(int id){
        Restaurant res = restaurantService.getById(id);

        for (Map.Entry<Integer, MenuItem> entry : res.getMenu().entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue().getFood() + ":" + entry.getValue().getPrise());
        }
    }

    private int doOrder(Restaurant restaurant){
        int cost = 0;
        int id, number;
        System.out.println("Выберите блюдо, если хотите закончить с выбором блюд нажмите на 0");
        while (true){
            System.out.println("Блюдо:");
            id = scan.nextInt();
            if(id==0){break;}
            System.out.println("Порция:");
            number = scan.nextInt();

            MenuItem selected = restaurant.getMenuItemById(id);

            cost += selected.getPrise() * number;

            System.out.println("Текущая сумма: " + cost);
        }
        if(cost==0){
            System.out.println("Что то пошло не так, попробуйте занова");
            System.exit(0);
        }
        scan.nextLine();
        return  cost;
    }

    public void status(OrderService order){
        order.nextState();
        order.nextState();
        order.nextState();
        order.nextState();
    }

    private void exit(){
        System.out.println("Оцените наше приложение на App Store");
        System.exit(0);
    }
}

