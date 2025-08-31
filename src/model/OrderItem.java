package model;

public class OrderItem {
    private final Product product;
    private int quantity;
    private double salePrice;

    public OrderItem(Product product, int quantity, double salePrice) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantidade deve ser > 0.");
        if (salePrice < 0) throw new IllegalArgumentException("Preço de venda deve ser >= 0.");
        this.product = product;
        this.quantity = quantity;
        this.salePrice = salePrice;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantidade deve ser > 0.");
        this.quantity = quantity;
    }
    public double getSalePrice() { return salePrice; }
    public void setSalePrice(double salePrice) {
        if (salePrice < 0) throw new IllegalArgumentException("Preço de venda deve ser >= 0.");
        this.salePrice = salePrice;
    }

    public double getTotal() { return quantity * salePrice; }

    public String toString() {
        return "OrderItem{product=%s, qty=%d, salePrice=%.2f, total=%.2f}"
                .formatted(product.getName(), quantity, salePrice, getTotal());
    }
}