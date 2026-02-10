package service;

import domain.Restaurant;
import repository.RestaurantRepository;

import java.util.List;

public class RestaurantService {

    private final RestaurantRepository repository;

    public RestaurantService(RestaurantRepository repository) {
        this.repository = repository;
    }

    public List<Restaurant> getAllRestaurants() {
        return repository.findAll();
    }

    public Restaurant getById(int id) {
        return repository.findById(id);
    }
}

