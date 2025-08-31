package model;

import java.time.LocalDateTime;
import java.util.*;

public class Order {
    private final String id;
    private final Customer customer;
    private final LocalDateTime createdAt;
    private OrderStatus status;
    private PaymentStatus paymentStatus;
    private final Map<String, OrderItem> itemsByProductId = new LinkedHashMap<>();

    public Order(String id, Customer customer) {
        this.id = id;
        this.customer = customer;
        this.createdAt = LocalDateTime.now();
        this.status = OrderStatus.OPEN;
        this.paymentStatus = PaymentStatus.NONE;
    }

    public String getId() {
        return id;
    }
    public Customer getCustomer() {
        return customer;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public OrderStatus getStatus() {
        return status;
    }
    public void setStatus(OrderStatus status) {
        this.status = status;
    }
    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }
    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public Collection<OrderItem> getItems() {
        return itemsByProductId.values();
    }
    public boolean hasItems() {
        return !itemsByProductId.isEmpty();
    }

    public void addItem(Product product, int quantity, double salePrice) {
        ensureOpen();
        itemsByProductId.merge(
                product.getId(),
                new OrderItem(product, quantity, salePrice),
                (oldItem, newItem) -> {
                    oldItem.setQuantity(oldItem.getQuantity() + newItem.getQuantity());
                    oldItem.setSalePrice(salePrice);
                    return oldItem;
                }
        );
    }

    public void removeItem(String productId) {
        ensureOpen();
        itemsByProductId.remove(productId);
    }

    public void changeItemQuantity(String productId, int newQuantity) {
        ensureOpen();
        OrderItem item = itemsByProductId.get(productId);
        if (item == null) throw new NoSuchElementException("Item não existe no pedido.");
        item.setQuantity(newQuantity);
    }

    public double getTotal() {
        return itemsByProductId.values().stream()
                .mapToDouble(OrderItem::getTotal)
                .sum();
    }

    private void ensureOpen() {
        if (status != OrderStatus.OPEN) {
            throw new IllegalStateException("Itens só podem ser alterados quando o pedido está ABERTO.");
        }
    }

    public String toString() {
        return "Order{id='%s', customer='%s', createdAt=%s, status=%s, payment=%s, total=%.2f, items=%s}"
                .formatted(id, customer.getName(), createdAt, status, paymentStatus, getTotal(), getItems());
    }
}