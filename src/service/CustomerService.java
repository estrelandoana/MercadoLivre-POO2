package service;

import model.Customer;
import repository.Repository;

import java.util.List;
import java.util.UUID;

public class CustomerService {
    private final Repository<String, Customer> repo;

    public CustomerService(Repository<String, Customer> repo) {
        this.repo = repo;
    }

    public Customer create(String name, String document, String email) {
        String id = UUID.randomUUID().toString();
        Customer c = new Customer(id, name, document, email);
        return repo.save(c);
    }

    public List<Customer> listAll() {
        return repo.findAll();
    }

    public Customer update(String id, String newName, String newEmail) {
        var c = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado."));
        if (newName != null && !newName.isBlank()) c.setName(newName);
        if (newEmail != null && !newEmail.isBlank()) c.setEmail(newEmail);
        return repo.save(c);
    }
}