package service;

import model.Customer;

public interface Notifier {
    void notify(Customer customer, String subject, String body);
}