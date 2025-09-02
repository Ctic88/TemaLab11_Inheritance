package models;

public class Food {
    private String name;
    private double price;
    private int quantity;
    private boolean inStock;

    public Food(String name, double price, int quantity, boolean inStock) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.inStock = inStock;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public boolean isInStock() { return inStock; }
    public void setInStock(boolean inStock) { this.inStock = inStock; }

    public void displayInfo() {
        System.out.println("\n" + name + ":");
        System.out.println("Price: " + price + "Ron");
        System.out.println("Available: " + quantity);
        System.out.println("In stock: " + (inStock ? "Yes" : "No"));
    }
}