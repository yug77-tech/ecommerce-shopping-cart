package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * ShoppingCart class managing the shopping cart operations
 */
public class ShoppingCart {
    private List<CartItem> items;
    private String cartId;

    // Constructor
    public ShoppingCart(String cartId) {
        this.cartId = cartId;
        this.items = new ArrayList<>();
    }

    // Add product to cart
    public boolean addProduct(Product product, int quantity) {
        if (product == null || quantity <= 0) {
            System.out.println("Invalid product or quantity!");
            return false;
        }

        if (!product.isInStock(quantity)) {
            System.out.println("Insufficient stock for " + product.getName());
            return false;
        }

        // Check if product already exists in cart
        Optional<CartItem> existingItem = findCartItem(product.getProductId());
        
        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            int newQuantity = item.getQuantity() + quantity;
            
            if (product.isInStock(newQuantity)) {
                item.increaseQuantity(quantity);
                System.out.println("Updated quantity for " + product.getName());
                return true;
            } else {
                System.out.println("Cannot add more. Insufficient stock!");
                return false;
            }
        } else {
            items.add(new CartItem(product, quantity));
            System.out.println(product.getName() + " added to cart!");
            return true;
        }
    }

    // Remove product from cart
    public boolean removeProduct(String productId) {
        Optional<CartItem> item = findCartItem(productId);
        
        if (item.isPresent()) {
            items.remove(item.get());
            System.out.println("Product removed from cart!");
            return true;
        } else {
            System.out.println("Product not found in cart!");
            return false;
        }
    }

    // Update product quantity in cart
    public boolean updateQuantity(String productId, int newQuantity) {
        if (newQuantity <= 0) {
            return removeProduct(productId);
        }

        Optional<CartItem> item = findCartItem(productId);
        
        if (item.isPresent()) {
            CartItem cartItem = item.get();
            
            if (cartItem.getProduct().isInStock(newQuantity)) {
                cartItem.setQuantity(newQuantity);
                System.out.println("Quantity updated successfully!");
                return true;
            } else {
                System.out.println("Insufficient stock!");
                return false;
            }
        } else {
            System.out.println("Product not found in cart!");
            return false;
        }
    }

    // Find cart item by product ID
    private Optional<CartItem> findCartItem(String productId) {
        return items.stream()
                .filter(item -> item.getProduct().getProductId().equals(productId))
                .findFirst();
    }

    // Calculate total price
    public double calculateTotal() {
        return items.stream()
                .mapToDouble(CartItem::getTotalPrice)
                .sum();
    }

    // Calculate tax (assuming 10% tax)
    public double calculateTax() {
        return calculateTotal() * 0.10;
    }

    // Calculate grand total (including tax)
    public double calculateGrandTotal() {
        return calculateTotal() + calculateTax();
    }

    // Get cart size
    public int getItemCount() {
        return items.stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }

    // Clear cart
    public void clearCart() {
        items.clear();
        System.out.println("Cart cleared!");
    }

    // Check if cart is empty
    public boolean isEmpty() {
        return items.isEmpty();
    }

    // Display cart contents
    public void displayCart() {
        if (isEmpty()) {
            System.out.println("\n🛒 Your cart is empty!");
            return;
        }

        System.out.println("\n" + "=".repeat(80));
        System.out.println("🛒 SHOPPING CART (ID: " + cartId + ")");
        System.out.println("=".repeat(80));
        
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }
        
        System.out.println("-".repeat(80));
        System.out.printf("Subtotal: $%.2f\n", calculateTotal());
        System.out.printf("Tax (10%%): $%.2f\n", calculateTax());
        System.out.printf("GRAND TOTAL: $%.2f\n", calculateGrandTotal());
        System.out.println("=".repeat(80));
    }

    // Getters
    public List<CartItem> getItems() {
        return new ArrayList<>(items);
    }

    public String getCartId() {
        return cartId;
    }
}
