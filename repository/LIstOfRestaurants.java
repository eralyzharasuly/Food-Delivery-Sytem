package repository;

import domain.MenuItem;
import domain.Restaurant;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LIstOfRestaurants implements RestaurantRepository{

    private final Map<Integer, Restaurant> storage = new HashMap<>();

    public LIstOfRestaurants() {
        Restaurant r1 = new Restaurant(1, "Салам Бро");
        r1.addMenuItem(new MenuItem(1,"Чизбургер   ", 1490));
        r1.addMenuItem(new MenuItem(2,"Гамбургер   ", 1290));
        r1.addMenuItem(new MenuItem(3,"Нанобургер  ", 1590));
        r1.addMenuItem(new MenuItem(4,"Хот Дог     ", 1290));
        r1.addMenuItem(new MenuItem(5,"Картошка Фри", 690));
        r1.addMenuItem(new MenuItem(6,"Кока Кола   ", 645));
        r1.addMenuItem(new MenuItem(7,"Фанта       ", 645));

        Restaurant r2 = new Restaurant(2, "Донер на Абайа");
        r2.addMenuItem(new MenuItem(1,"Куриный Донер", 1795));
        r2.addMenuItem(new MenuItem(2,"Говяжий Донер", 2095));
        r2.addMenuItem(new MenuItem(3,"Ассорти Донер", 2195));
        r2.addMenuItem(new MenuItem(4,"Кока Кола    ", 595));
        r2.addMenuItem(new MenuItem(5,"Фанта        ", 595));

        Restaurant r3 = new Restaurant(3, "Окадзаки");
        r3.addMenuItem(new MenuItem(1,"Яссай Темпура    ", 2900));
        r3.addMenuItem(new MenuItem(2,"Поцелуй Гейши    ", 39000));
        r3.addMenuItem(new MenuItem(3,"Аляска Запеченная", 2900));
        r3.addMenuItem(new MenuItem(4,"Филадельфия      ", 3600));
        r3.addMenuItem(new MenuItem(5,"Аляска Запеченная", 2900));
        r3.addMenuItem(new MenuItem(6,"Калифорная       ", 2600));
        r3.addMenuItem(new MenuItem(7,"Морс Смородина   ", 2600));
        r3.addMenuItem(new MenuItem(8,"Кока Кола        ", 1400));

        storage.put(r1.getId(), r1);
        storage.put(r2.getId(), r2);
        storage.put(r3.getId(), r3);
    }
    @Override
    public Restaurant findById(int id) {
        return storage.get(id);
    }

    @Override
    public List<Restaurant> findAll() {
        return new ArrayList<>(storage.values());
    }
}

