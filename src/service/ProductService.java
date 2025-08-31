package service;

import model.Product;
import repository.Repository;

import java.util.List;
import java.util.UUID;

public class ProductService {
    private final Repository<String, Product> repo;

    public ProductService(Repository<String, Product> repo) {
        this.repo = repo;
    }

    public Product create(String name, String description, double basePrice) {
        String id = UUID.randomUUID().toString();
        Product p = new Product(id, name, basePrice);
        return repo.save(p);
    }

    public List<Product> listAll() {
        return repo.findAll();
    }

    public Product update(String id, String newName, Double newBasePrice) {
        var p = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Produto não encontrado."));
        if (newName != null && !newName.isBlank()) p.setName(newName);
        if (newBasePrice != null && newBasePrice >= 0) p.setBasePrice(newBasePrice);
        return repo.save(p);
    }
}