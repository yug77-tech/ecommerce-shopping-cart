package main;

/**
 * Product class representing items available in the e-commerce store
 */
public class Product {
    private String productId;
    private String name;
    private String description;
    private double price;
    private int stockQuantity;
    private String category;

    // Constructor
    public Product(String productId, String name, String description, double price, int stockQuantity, String category) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.category = category;
    }

    // Getters and Setters
    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    // Check if product is in stock
    public boolean isInStock(int quantity) {
        return stockQuantity >= quantity;
    }

    // Reduce stock after purchase
    public void reduceStock(int quantity) {
        if (isInStock(quantity)) {
            this.stockQuantity -= quantity;
        }
    }

    @Override
    public String toString() {
        return String.format("ID: %s | %s | $%.2f | Category: %s | Stock: %d\nDescription: %s",
                productId, name, price, category, stockQuantity, description);
    }
}
