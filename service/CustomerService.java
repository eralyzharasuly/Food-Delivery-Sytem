package service;

import domain.Customer;
import repository.CustomerRepository;

public class CustomerService {
    private CustomerRepository repository;

    public CustomerService(CustomerRepository repository){
        this.repository=repository;
    }

    public boolean check(String name){
        return repository.findByName(name)!=null;
    }

    public Customer get(String name) {
        return repository.findByName(name);
    }
}

