package service;

import model.Customer;

public class ConsoleEmailNotifier implements Notifier {
    @Override
    public void notify(Customer customer, String subject, String body) {
        System.out.printf("[EMAIL] Para: %s <%s>%nAssunto: %s%n%s%n%n",
                customer.getName(),
                customer.getEmail() == null ? "(sem email)" : customer.getEmail(),
                subject,
                body);
    }
}