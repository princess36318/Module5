package homework5.Prototype;

public class Discount implements ICloneable<Discount> {
    private String description;
    private double percentage; // % скидки

    public Discount(String description, double percentage) {
        this.description = description;
        this.percentage = percentage;
    }

    @Override
    public Discount clone() {
        return new Discount(this.description, this.percentage);
    }

    @Override
    public String toString() {
        return description + " (" + percentage + "%)";
    }

    public double getPercentage() {
        return percentage;
    }
}
