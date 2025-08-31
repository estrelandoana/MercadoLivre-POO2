package repository;

import model.Product;
import java.util.*;

public class InMemoryProductRepository implements Repository<String, Product> {
    private final Map<String, Product> db = new LinkedHashMap<>();

    @Override public Product save(Product entity) {
        db.put(entity.getId(), entity); return entity;
    }
    @Override public Optional<Product> findById(String id) {
        return Optional.ofNullable(db.get(id));
    }
    @Override public List<Product> findAll() {
        return new ArrayList<>(db.values());
    }
}