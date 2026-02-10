package repository;

import domain.Restaurant;
import java.util.List;

public interface RestaurantRepository {
    Restaurant findById(int id);
    List<Restaurant> findAll();
}


