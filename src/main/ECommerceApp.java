package main;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Main E-Commerce Application
 */
public class ECommerceApp {
    private ProductCatalog catalog;
    private ShoppingCart cart;
    private CheckoutSystem checkoutSystem;
    private Scanner scanner;

    // Constructor
    public ECommerceApp() {
        this.catalog = new ProductCatalog();
        this.cart = new ShoppingCart("CART-001");
        this.checkoutSystem = new CheckoutSystem();
        this.scanner = new Scanner(System.in);
    }

    // Start the application
    public void start() {
        displayWelcome();
        
        boolean running = true;
        while (running) {
            displayMainMenu();
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    browseProducts();
                    break;
                case "2":
                    searchProducts();
                    break;
                case "3":
                    browseByCategory();
                    break;
                case "4":
                    addProductToCart();
                    break;
                case "5":
                    viewCart();
                    break;
                case "6":
                    manageCart();
                    break;
                case "7":
                    checkout();
                    break;
                case "8":
                    running = false;
                    displayGoodbye();
                    break;
                default:
                    System.out.println("\n❌ Invalid choice! Please try again.");
            }
            
            if (running) {
                pressEnterToContinue();
            }
        }
        
        cleanup();
    }

    // Display welcome message
    private void displayWelcome() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("🛍️  WELCOME TO E-COMMERCE SHOPPING CART SYSTEM  🛍️");
        System.out.println("=".repeat(80));
        System.out.println("Your one-stop shop for all your needs!");
        System.out.println("=".repeat(80));
    }

    // Display main menu
    private void displayMainMenu() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("🏠 MAIN MENU");
        System.out.println("=".repeat(80));
        System.out.println("1. Browse All Products");
        System.out.println("2. Search Products");
        System.out.println("3. Browse by Category");
        System.out.println("4. Add Product to Cart");
        System.out.println("5. View Shopping Cart");
        System.out.println("6. Manage Cart (Update/Remove Items)");
        System.out.println("7. Proceed to Checkout");
        System.out.println("8. Exit");
        System.out.println("=".repeat(80));
        System.out.printf("🛒 Cart Items: %d | Total: $%.2f\n", cart.getItemCount(), cart.calculateGrandTotal());
        System.out.println("=".repeat(80));
        System.out.print("Enter your choice (1-8): ");
    }

    // Browse all products
    private void browseProducts() {
        catalog.displayAllProducts();
    }

    // Search products
    private void searchProducts() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("🔍 SEARCH PRODUCTS");
        System.out.println("=".repeat(80));
        System.out.print("Enter product name to search: ");
        String keyword = scanner.nextLine().trim();
        
        List<Product> results = catalog.searchByName(keyword);
        
        if (results.isEmpty()) {
            System.out.println("\n❌ No products found matching: " + keyword);
        } else {
            System.out.println("\n✅ Found " + results.size() + " product(s):");
            System.out.println("-".repeat(80));
            for (int i = 0; i < results.size(); i++) {
                System.out.println("\n" + (i + 1) + ". " + results.get(i));
                System.out.println("-".repeat(80));
            }
        }
    }

    // Browse by category
    private void browseByCategory() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("📂 BROWSE BY CATEGORY");
        System.out.println("=".repeat(80));
        
        List<String> categories = catalog.getAllCategories();
        System.out.println("Available Categories:");
        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i));
        }
        
        System.out.print("\nEnter category name: ");
        String category = scanner.nextLine().trim();
        
        catalog.displayProductsByCategory(category);
    }

    // Add product to cart
    private void addProductToCart() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("➕ ADD PRODUCT TO CART");
        System.out.println("=".repeat(80));
        System.out.print("Enter Product ID: ");
        String productId = scanner.nextLine().trim();
        
        Optional<Product> productOpt = catalog.findProductById(productId);
        
        if (productOpt.isPresent()) {
            Product product = productOpt.get();
            System.out.println("\nSelected Product:");
            System.out.println(product);
            
            System.out.print("\nEnter quantity: ");
            try {
                int quantity = Integer.parseInt(scanner.nextLine().trim());
                cart.addProduct(product, quantity);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid quantity!");
            }
        } else {
            System.out.println("❌ Product not found with ID: " + productId);
        }
    }

    // View cart
    private void viewCart() {
        cart.displayCart();
    }

    // Manage cart
    private void manageCart() {
        if (cart.isEmpty()) {
            System.out.println("\n🛒 Your cart is empty!");
            return;
        }
        
        cart.displayCart();
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("⚙️  CART MANAGEMENT");
        System.out.println("=".repeat(80));
        System.out.println("1. Update Product Quantity");
        System.out.println("2. Remove Product from Cart");
        System.out.println("3. Clear Entire Cart");
        System.out.println("4. Back to Main Menu");
        System.out.print("\nEnter your choice (1-4): ");
        
        String choice = scanner.nextLine().trim();
        
        switch (choice) {
            case "1":
                updateQuantity();
                break;
            case "2":
                removeProduct();
                break;
            case "3":
                clearCart();
                break;
            case "4":
                break;
            default:
                System.out.println("❌ Invalid choice!");
        }
    }

    // Update quantity
    private void updateQuantity() {
        System.out.print("\nEnter Product ID to update: ");
        String productId = scanner.nextLine().trim();
        
        System.out.print("Enter new quantity (0 to remove): ");
        try {
            int quantity = Integer.parseInt(scanner.nextLine().trim());
            cart.updateQuantity(productId, quantity);
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid quantity!");
        }
    }

    // Remove product
    private void removeProduct() {
        System.out.print("\nEnter Product ID to remove: ");
        String productId = scanner.nextLine().trim();
        cart.removeProduct(productId);
    }

    // Clear cart
    private void clearCart() {
        System.out.print("\n⚠️  Are you sure you want to clear the entire cart? (yes/no): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        
        if (confirm.equals("yes") || confirm.equals("y")) {
            cart.clearCart();
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    // Checkout
    private void checkout() {
        if (cart.isEmpty()) {
            System.out.println("\n❌ Your cart is empty! Add some products first.");
            return;
        }
        
        Order order = checkoutSystem.processCheckout(cart);
        
        if (order != null) {
            System.out.println("\n🎉 Thank you for your order!");
            System.out.println("Your order ID is: " + order.getOrderId());
        }
    }

    // Display goodbye message
    private void displayGoodbye() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("👋 Thank you for using E-Commerce Shopping Cart System!");
        System.out.println("We hope to see you again soon! 🛍️");
        System.out.println("=".repeat(80));
    }

    // Press enter to continue
    private void pressEnterToContinue() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }

    // Cleanup resources
    private void cleanup() {
        checkoutSystem.close();
        if (scanner != null) {
            scanner.close();
        }
    }

    // Main method
    public static void main(String[] args) {
        ECommerceApp app = new ECommerceApp();
        app.start();
    }
}
