package homework5.Prototype;

import java.util.ArrayList;
import java.util.List;

public class Order implements ICloneable<Order> {
    private List<Product> products = new ArrayList<>();
    private double deliveryCost;
    private Discount discount;
    private String paymentMethod;

    public Order(double deliveryCost, String paymentMethod) {
        this.deliveryCost = deliveryCost;
        this.paymentMethod = paymentMethod;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void setDiscount(Discount discount) {
        this.discount = discount;
    }

    public double calculateTotal() {
        double total = deliveryCost;
        for (Product p : products) total += p.getTotalPrice();

        if (discount != null)
            total -= total * (discount.getPercentage() / 100.0);

        return total;
    }

    @Override
    public Order clone() {
        Order cloned = new Order(this.deliveryCost, this.paymentMethod);
        for (Product p : products)
            cloned.addProduct(p.clone()); // глубокое клонирование списка
        if (this.discount != null)
            cloned.setDiscount(this.discount.clone());
        return cloned;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("🛒 Заказ:\n");
        for (Product p : products)
            sb.append(" • ").append(p).append("\n");
        sb.append("Доставка: ").append(deliveryCost).append(" ₸\n");
        sb.append("Оплата: ").append(paymentMethod).append("\n");
        if (discount != null)
            sb.append("Скидка: ").append(discount).append("\n");
        sb.append("Итого: ").append(String.format("%.2f ₸", calculateTotal())).append("\n");
        return sb.toString();
    }
}
