package practice5.Prototype;

public class Skill implements IPrototype<Skill> {
    private String name;
    private String type; // "магическая" или "физическая"
    private int power;

    public Skill(String name, String type, int power) {
        this.name = name;
        this.type = type;
        this.power = power;
    }

    public String getName() { return name; }
    public String getType() { return type; }
    public int getPower() { return power; }

    public void setName(String name) { this.name = name; }
    public void setType(String type) { this.type = type; }
    public void setPower(int power) { this.power = power; }

    @Override
    public Skill clone() {
        return new Skill(this.name, this.type, this.power);
    }

    @Override
    public String toString() {
        return name + " [" + type + ", сила: " + power + "]";
    }
}
