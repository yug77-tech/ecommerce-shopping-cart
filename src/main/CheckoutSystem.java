package main;

import java.util.Scanner;
import java.util.UUID;

/**
 * CheckoutSystem class handling the checkout process
 */
public class CheckoutSystem {
    private Scanner scanner;

    // Constructor
    public CheckoutSystem() {
        this.scanner = new Scanner(System.in);
    }

    // Process checkout
    public Order processCheckout(ShoppingCart cart) {
        if (cart.isEmpty()) {
            System.out.println("\n❌ Cannot checkout with an empty cart!");
            return null;
        }

        System.out.println("\n" + "=".repeat(80));
        System.out.println("🛒 CHECKOUT PROCESS");
        System.out.println("=".repeat(80));

        // Display cart summary
        cart.displayCart();

        // Get customer information
        System.out.print("\nEnter your full name: ");
        String customerName = scanner.nextLine().trim();

        System.out.print("Enter shipping address: ");
        String shippingAddress = scanner.nextLine().trim();

        // Payment method selection
        String paymentMethod = selectPaymentMethod();

        if (paymentMethod == null) {
            System.out.println("\n❌ Checkout cancelled!");
            return null;
        }

        // Process payment
        boolean paymentSuccess = processPayment(paymentMethod, cart.calculateGrandTotal());

        if (!paymentSuccess) {
            System.out.println("\n❌ Payment failed! Checkout cancelled.");
            return null;
        }

        // Create order
        String orderId = generateOrderId();
        Order order = new Order(
            orderId,
            cart.getItems(),
            cart.calculateTotal(),
            cart.calculateTax(),
            customerName,
            shippingAddress,
            paymentMethod
        );

        // Update product stock
        updateProductStock(cart);

        // Display order confirmation
        order.displayOrderSummary();

        // Clear cart after successful checkout
        cart.clearCart();

        return order;
    }

    // Select payment method
    private String selectPaymentMethod() {
        System.out.println("\n" + "-".repeat(80));
        System.out.println("💳 SELECT PAYMENT METHOD:");
        System.out.println("-".repeat(80));
        System.out.println("1. Credit Card");
        System.out.println("2. Debit Card");
        System.out.println("3. PayPal");
        System.out.println("4. Cash on Delivery");
        System.out.println("5. Cancel Checkout");
        System.out.print("\nEnter your choice (1-5): ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                return "Credit Card";
            case "2":
                return "Debit Card";
            case "3":
                return "PayPal";
            case "4":
                return "Cash on Delivery";
            case "5":
                return null;
            default:
                System.out.println("Invalid choice! Please try again.");
                return selectPaymentMethod();
        }
    }

    // Process payment (simulated)
    private boolean processPayment(String paymentMethod, double amount) {
        System.out.println("\n" + "-".repeat(80));
        System.out.println("💰 PROCESSING PAYMENT...");
        System.out.println("-".repeat(80));
        System.out.printf("Payment Method: %s\n", paymentMethod);
        System.out.printf("Amount to be charged: $%.2f\n", amount);

        if (!paymentMethod.equals("Cash on Delivery")) {
            System.out.print("\nEnter card number (or 'cancel' to abort): ");
            String cardNumber = scanner.nextLine().trim();

            if (cardNumber.equalsIgnoreCase("cancel")) {
                return false;
            }

            System.out.print("Enter CVV: ");
            String cvv = scanner.nextLine().trim();

            // Simulate payment processing
            System.out.println("\n⏳ Processing payment...");
            try {
                Thread.sleep(2000); // Simulate processing delay
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("✅ Payment successful!");
        return true;
    }

    // Update product stock after successful order
    private void updateProductStock(ShoppingCart cart) {
        for (CartItem item : cart.getItems()) {
            item.getProduct().reduceStock(item.getQuantity());
        }
    }

    // Generate unique order ID
    private String generateOrderId() {
        return "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    // Close scanner
    public void close() {
        if (scanner != null) {
            scanner.close();
        }
    }
}
