package repository;

import model.Order;
import java.util.*;

public class InMemoryOrderRepository implements Repository<String, Order> {
    private final Map<String, Order> db = new LinkedHashMap<>();

    @Override public Order save(Order entity) {
        db.put(entity.getId(), entity); return entity;
    }
    @Override public Optional<Order> findById(String id) {
        return Optional.ofNullable(db.get(id));
    }
    @Override public List<Order> findAll() {
        return new ArrayList<>(db.values());
    }
}