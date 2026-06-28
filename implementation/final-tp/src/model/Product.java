package model;

public class Product {

    private String name;
    private int stock;
    private double price;
    private ProductType category;

    public Product() {
    }

    public Product(String name, int stock, double price, ProductType category) {
        this.name = name;
        this.stock = stock;
        this.price = price;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public ProductType getCategory() {
        return category;
    }

    public void setCategory(ProductType category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return " Product { " +
            "name = '" + name + '\'' +
            ", stock = " + stock +
            ", price = " + price +
            ", category = " + category +
            '}';
    }
}
