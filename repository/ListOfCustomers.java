package repository;

import domain.Customer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ListOfCustomers implements CustomerRepository{

    private Map<String, Customer> storage = new HashMap<>();

    public ListOfCustomers() {

        storage.put("ералы", new Customer("Ералы"));
        storage.put("мади", new Customer("Мади"));
        storage.put("ернур", new Customer("Ернур"));
        storage.put("асанали", new Customer("Асанали"));
    }

    @Override
    public Customer findByName(String name) {
        return storage.get(name.toLowerCase());
    }

    @Override
    public List<Customer> findAll() {
        return new ArrayList<>(storage.values());
    }

}

