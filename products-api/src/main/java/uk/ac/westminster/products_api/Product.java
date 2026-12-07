package uk.ac.westminster.products_api;

public abstract class Product {

    // Private fields - encapsulation
    private Long id;
    private String name;
    private double price;

    // No-argument constructor
    public Product() {
    }

    // Constructor with all product details
    public Product(Long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getters allow other classes to read the private fields
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }


    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }
//an abstract method has no body, each concrete subclass must provide it's own implementation
    public abstract String getSummary();

}
