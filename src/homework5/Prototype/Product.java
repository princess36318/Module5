package homework5.Prototype;

public class Product implements ICloneable<Product> {
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Глубокое клонирование
    @Override
    public Product clone() {
        return new Product(this.name, this.price, this.quantity);
    }

    @Override
    public String toString() {
        return name + " (цена: " + price + " x " + quantity + ")";
    }

    public double getTotalPrice() {
        return price * quantity;
    }
}
