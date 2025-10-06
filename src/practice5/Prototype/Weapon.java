package practice5.Prototype;

public class Weapon implements IPrototype<Weapon> {
    private String name;
    private int damage;

    public Weapon(String name, int damage) {
        this.name = name;
        this.damage = damage;
    }

    public String getName() { return name; }
    public int getDamage() { return damage; }

    public void setName(String name) { this.name = name; }
    public void setDamage(int damage) { this.damage = damage; }

    @Override
    public Weapon clone() {
        return new Weapon(this.name, this.damage);
    }

    @Override
    public String toString() {
        return name + " (Урон: " + damage + ")";
    }
}

