# E-Commerce Shopping Cart System

## 🛍️ Project Overview

A comprehensive Java-based E-Commerce Shopping Cart System designed for online shopping platforms. This application provides full functionality for product browsing, cart management, and checkout processing.

## ✨ Features

### Product Management
- **Product Catalog**: Browse extensive product listings with detailed information
- **Product Search**: Search products by name or keyword
- **Category Browsing**: Filter products by categories
- **Stock Management**: Real-time stock availability checking

### Shopping Cart
- **Add to Cart**: Add products with desired quantities
- **Update Quantity**: Modify product quantities in cart
- **Remove Items**: Remove unwanted products from cart
- **Clear Cart**: Empty entire shopping cart
- **Cart Summary**: View real-time cart totals and item counts

### Checkout System
- **Customer Information**: Collect shipping and contact details
- **Multiple Payment Methods**: Support for Credit Card, Debit Card, PayPal, and Cash on Delivery
- **Tax Calculation**: Automatic 10% tax calculation
- **Order Confirmation**: Generate unique order IDs and confirmation details
- **Stock Updates**: Automatic inventory updates after successful orders

## 📁 Project Structure

```
ecommerce-shopping-cart/
│
├── src/
│   └── main/
│       ├── Product.java           # Product entity class
│       ├── CartItem.java          # Shopping cart item class
│       ├── ShoppingCart.java      # Shopping cart management
│       ├── ProductCatalog.java    # Product catalog management
│       ├── Order.java             # Order entity class
│       ├── CheckoutSystem.java    # Checkout processing
│       └── ECommerceApp.java      # Main application class
│
└── README.md                      # Project documentation
```

## 🚀 How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Command line terminal

### Compilation

```bash
# Navigate to the project directory
cd ecommerce-shopping-cart

# Compile all Java files
javac -d bin src/main/*.java
```

### Execution

```bash
# Run the application
java -cp bin main.ECommerceApp
```

### Alternative: Direct Compilation and Execution

```bash
# Compile
javac src/main/*.java

# Run
java -cp src main.ECommerceApp
```

## 📖 Usage Guide

### Main Menu Options

1. **Browse All Products**: View complete product catalog
2. **Search Products**: Find products by name
3. **Browse by Category**: Filter products by category
4. **Add Product to Cart**: Add items to shopping cart
5. **View Shopping Cart**: See current cart contents and totals
6. **Manage Cart**: Update quantities or remove items
7. **Proceed to Checkout**: Complete your purchase
8. **Exit**: Close the application

### Sample Product Catalog

The system comes pre-loaded with 10 sample products across categories:
- **Electronics**: Laptop, Smartphone, Headphones, Smart Watch
- **Home Appliances**: Coffee Maker, Blender
- **Sports**: Running Shoes, Yoga Mat
- **Books**: Java Programming Guide
- **Home & Office**: Desk Lamp

## 💡 Key Features Implementation

### Object-Oriented Design
- Clean separation of concerns with dedicated classes
- Encapsulation of business logic
- Reusable components

### Cart Management
- Automatic quantity updates for existing products
- Stock validation before adding items
- Real-time price calculations

### Checkout Process
- Customer information collection
- Multiple payment method support
- Order confirmation with unique IDs
- Automatic stock reduction

### User Experience
- Clear menu navigation
- Detailed product information
- Real-time cart updates
- Professional order summaries

## 🎯 Use Cases

1. **Online Retail Store**: Full-featured shopping experience
2. **Educational Project**: Learn Java OOP concepts
3. **Portfolio Demonstration**: Showcase programming skills
4. **Internship Assignment**: Complete e-commerce implementation

## 🔧 Technical Specifications

- **Language**: Java
- **Architecture**: Object-Oriented Programming (OOP)
- **Design Patterns**: MVC-inspired separation
- **Data Structures**: ArrayList, Optional, Streams
- **Java Features**: Lambda expressions, Stream API, Date/Time API

## 📝 Class Descriptions

### Product.java
Represents individual products with properties like ID, name, price, stock, and category.

### CartItem.java
Represents a product in the cart with quantity and total price calculations.

### ShoppingCart.java
Manages cart operations: add, remove, update, calculate totals, and display contents.

### ProductCatalog.java
Manages product inventory with search, filter, and display capabilities.

### Order.java
Represents completed orders with customer details, items, and payment information.

### CheckoutSystem.java
Handles checkout process including payment and order creation.

### ECommerceApp.java
Main application class providing user interface and menu navigation.

## 🎓 Learning Outcomes

- Java OOP principles (Encapsulation, Inheritance, Polymorphism)
- Collections Framework usage
- Stream API and Lambda expressions
- Exception handling
- Date/Time API
- User input validation
- Business logic implementation

## 🔄 Future Enhancements

- Database integration (MySQL/PostgreSQL)
- User authentication and registration
- Order history tracking
- Product reviews and ratings
- Discount codes and promotions
- Multi-currency support
- Email notifications
- GUI implementation (JavaFX/Swing)

## 👨‍💻 Developer

Created as part of the 2026 Java Development Internship Program

## 📄 License

This project is created for educational purposes as part of an internship program.

## 🤝 Contributing

This is an internship project. Feedback and suggestions are welcome!

## 📞 Support

For questions or issues, please contact through the internship program channels.

---

**Happy Shopping! 🛒✨**
