package repository;

import model.Customer;
import java.util.*;

public class InMemoryCustomerRepository implements Repository<String, Customer> {
    private final Map<String, Customer> db = new LinkedHashMap<>();

    @Override public Customer save(Customer entity) {
        db.put(entity.getId(), entity); return entity;
    }
    @Override public Optional<Customer> findById(String id) {
        return Optional.ofNullable(db.get(id));
    }
    @Override public List<Customer> findAll() {
        return new ArrayList<>(db.values());
    }
}