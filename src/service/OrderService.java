package service;

import model.*;
import repository.Repository;

import java.util.UUID;

public class OrderService {
    private final Repository<String, Order> orderRepo;
    private final Repository<String, Product> productRepo;
    private final Notifier notifier;

    public OrderService(Repository<String, Order> orderRepo,
                        Repository<String, Product> productRepo,
                        Notifier notifier) {
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
        this.notifier = notifier;
    }

    public Order createOrder(Customer customer) {
        String id = UUID.randomUUID().toString();
        Order order = new Order(id, customer);
        return orderRepo.save(order);
    }

    public void addItem(String orderId, String productId, int quantity, double salePrice) {
        Order order = getOrder(orderId);
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado."));
        order.addItem(product, quantity, salePrice);
        orderRepo.save(order);
    }

    public void removeItem(String orderId, String productId) {
        Order order = getOrder(orderId);
        order.removeItem(productId);
        orderRepo.save(order);
    }

    public void changeItemQuantity(String orderId, String productId, int newQuantity) {
        Order order = getOrder(orderId);
        order.changeItemQuantity(productId, newQuantity);
        orderRepo.save(order);
    }

    public void finalizeOrder(String orderId) {
        Order order = getOrder(orderId);
        if (!order.hasItems()) throw new IllegalStateException("Pedido precisa ter ao menos um item.");
        if (order.getTotal() <= 0) throw new IllegalStateException("Total do pedido deve ser maior que zero.");

        order.setStatus(OrderStatus.AWAITING_PAYMENT);
        order.setPaymentStatus(PaymentStatus.AWAITING_PAYMENT);
        orderRepo.save(order);

        notifier.notify(order.getCustomer(),
                "Pedido aguardando pagamento",
                "Seu pedido %s foi finalizado. Total: R$ %.2f. Status: Aguardando pagamento."
                        .formatted(order.getId(), order.getTotal()));
    }

    public void pay(String orderId) {
        Order order = getOrder(orderId);
        if (order.getPaymentStatus() != PaymentStatus.AWAITING_PAYMENT) {
            throw new IllegalStateException("Pagamento só é permitido quando o pedido está 'Aguardando pagamento'.");
        }
        order.setPaymentStatus(PaymentStatus.PAID);
        order.setStatus(OrderStatus.PAID);
        orderRepo.save(order);

        notifier.notify(order.getCustomer(),
                "Pagamento confirmado",
                "Pagamento do pedido %s confirmado. Total: R$ %.2f."
                        .formatted(order.getId(), order.getTotal()));
    }

    public void deliver(String orderId) {
        Order order = getOrder(orderId);
        if (order.getPaymentStatus() != PaymentStatus.PAID) {
            throw new IllegalStateException("Entrega só é permitida após o pagamento.");
        }
        order.setStatus(OrderStatus.FINALIZED);
        orderRepo.save(order);

        notifier.notify(order.getCustomer(),
                "Pedido entregue",
                "Seu pedido %s foi entregue. Obrigado por comprar com a gente!"
                        .formatted(order.getId()));
    }

    private Order getOrder(String orderId) {
        return orderRepo.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Pedido não encontrado."));
    }
}