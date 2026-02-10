package repository;

import java.util.List;
import domain.Customer;

public interface CustomerRepository {
    Customer findByName(String name);
    List<Customer> findAll();
}

