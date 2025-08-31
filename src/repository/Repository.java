package repository;

import java.util.*;

public interface Repository<ID, T> {
    T save(T entity);
    Optional<T> findById(ID id);
    List<T> findAll();
}