package model;

import java.util.*;

public class Customer {
    private final String id;
    private String name;
    private String document;
    private String email;

    public Customer(String id, String name, String document, String email) {
        this.id = id;
        this.name = name;
        this.document = document;
        this.email = email;
    }

    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getDocument() {
        return document;
    }
    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Customer)) return false;
        return Objects.equals(id, ((Customer) o).id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Customer{id='%s', name='%s', document='%s', email='%s'}"
                .formatted(id, name, document, email);
    }
}