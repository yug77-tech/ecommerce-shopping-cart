package main;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Order class representing a completed order
 */
public class Order {
    private String orderId;
    private List<CartItem> items;
    private double subtotal;
    private double tax;
    private double grandTotal;
    private String customerName;
    private String shippingAddress;
    private String paymentMethod;
    private LocalDateTime orderDate;
    private OrderStatus status;

    // Order status enum
    public enum OrderStatus {
        PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED
    }

    // Constructor
    public Order(String orderId, List<CartItem> items, double subtotal, double tax, 
                 String customerName, String shippingAddress, String paymentMethod) {
        this.orderId = orderId;
        this.items = new ArrayList<>(items);
        this.subtotal = subtotal;
        this.tax = tax;
        this.grandTotal = subtotal + tax;
        this.customerName = customerName;
        this.shippingAddress = shippingAddress;
        this.paymentMethod = paymentMethod;
        this.orderDate = LocalDateTime.now();
        this.status = OrderStatus.CONFIRMED;
    }

    // Display order details
    public void displayOrderSummary() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("📄 ORDER CONFIRMATION");
        System.out.println("=".repeat(80));
        System.out.println("Order ID: " + orderId);
        System.out.println("Order Date: " + orderDate.format(formatter));
        System.out.println("Status: " + status);
        System.out.println("\nCustomer: " + customerName);
        System.out.println("Shipping Address: " + shippingAddress);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("\n" + "-".repeat(80));
        System.out.println("ORDER ITEMS:");
        System.out.println("-".repeat(80));
        
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }
        
        System.out.println("-".repeat(80));
        System.out.printf("Subtotal: $%.2f\n", subtotal);
        System.out.printf("Tax (10%%): $%.2f\n", tax);
        System.out.printf("GRAND TOTAL: $%.2f\n", grandTotal);
        System.out.println("=".repeat(80));
        System.out.println("✅ Order placed successfully! Thank you for your purchase!");
        System.out.println("=".repeat(80));
    }

    // Getters
    public String getOrderId() {
        return orderId;
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items);
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getTax() {
        return tax;
    }

    public double getGrandTotal() {
        return grandTotal;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
