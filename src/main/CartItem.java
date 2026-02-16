package main;

/**
 * CartItem class representing a product in the shopping cart
 */
public class CartItem {
    private Product product;
    private int quantity;

    // Constructor
    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    // Getters and Setters
    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Calculate total price for this item
    public double getTotalPrice() {
        return product.getPrice() * quantity;
    }

    // Increase quantity
    public void increaseQuantity(int amount) {
        this.quantity += amount;
    }

    // Decrease quantity
    public void decreaseQuantity(int amount) {
        this.quantity = Math.max(0, this.quantity - amount);
    }

    @Override
    public String toString() {
        return String.format("%s | Qty: %d | Price: $%.2f | Total: $%.2f",
                product.getName(), quantity, product.getPrice(), getTotalPrice());
    }
}
