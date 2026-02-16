package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * ProductCatalog class managing all available products
 */
public class ProductCatalog {
    private List<Product> products;

    // Constructor
    public ProductCatalog() {
        this.products = new ArrayList<>();
        initializeSampleProducts();
    }

    // Initialize with sample products
    private void initializeSampleProducts() {
        products.add(new Product("P001", "Laptop", "High-performance laptop with 16GB RAM", 899.99, 15, "Electronics"));
        products.add(new Product("P002", "Smartphone", "Latest 5G smartphone with 128GB storage", 699.99, 25, "Electronics"));
        products.add(new Product("P003", "Headphones", "Noise-cancelling wireless headphones", 199.99, 50, "Electronics"));
        products.add(new Product("P004", "Smart Watch", "Fitness tracking smartwatch", 249.99, 30, "Electronics"));
        products.add(new Product("P005", "Coffee Maker", "Automatic coffee maker with timer", 79.99, 20, "Home Appliances"));
        products.add(new Product("P006", "Blender", "High-speed blender for smoothies", 49.99, 35, "Home Appliances"));
        products.add(new Product("P007", "Running Shoes", "Comfortable running shoes size 10", 89.99, 40, "Sports"));
        products.add(new Product("P008", "Yoga Mat", "Non-slip yoga mat with carrying strap", 29.99, 60, "Sports"));
        products.add(new Product("P009", "Book - Java Programming", "Complete guide to Java development", 39.99, 100, "Books"));
        products.add(new Product("P010", "Desk Lamp", "LED desk lamp with adjustable brightness", 34.99, 45, "Home & Office"));
    }

    // Add new product
    public void addProduct(Product product) {
        if (product != null && !productExists(product.getProductId())) {
            products.add(product);
            System.out.println("Product added to catalog!");
        } else {
            System.out.println("Product already exists or invalid!");
        }
    }

    // Find product by ID
    public Optional<Product> findProductById(String productId) {
        return products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();
    }

    // Search products by name
    public List<Product> searchByName(String keyword) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Search products by category
    public List<Product> searchByCategory(String category) {
        return products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    // Get products by price range
    public List<Product> getProductsByPriceRange(double minPrice, double maxPrice) {
        return products.stream()
                .filter(p -> p.getPrice() >= minPrice && p.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    // Check if product exists
    private boolean productExists(String productId) {
        return products.stream()
                .anyMatch(p -> p.getProductId().equals(productId));
    }

    // Display all products
    public void displayAllProducts() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("📦 PRODUCT CATALOG");
        System.out.println("=".repeat(80));
        
        if (products.isEmpty()) {
            System.out.println("No products available.");
        } else {
            for (int i = 0; i < products.size(); i++) {
                System.out.println("\n" + (i + 1) + ". " + products.get(i));
                System.out.println("-".repeat(80));
            }
        }
    }

    // Display products by category
    public void displayProductsByCategory(String category) {
        List<Product> categoryProducts = searchByCategory(category);
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("📦 PRODUCTS IN CATEGORY: " + category.toUpperCase());
        System.out.println("=".repeat(80));
        
        if (categoryProducts.isEmpty()) {
            System.out.println("No products found in this category.");
        } else {
            for (int i = 0; i < categoryProducts.size(); i++) {
                System.out.println("\n" + (i + 1) + ". " + categoryProducts.get(i));
                System.out.println("-".repeat(80));
            }
        }
    }

    // Get all products
    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    // Get all categories
    public List<String> getAllCategories() {
        return products.stream()
                .map(Product::getCategory)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }
}
