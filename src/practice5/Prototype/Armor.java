package practice5.Prototype;

public class Armor implements IPrototype<Armor> {
    private String name;
    private int defense;

    public Armor(String name, int defense) {
        this.name = name;
        this.defense = defense;
    }

    public String getName() { return name; }
    public int getDefense() { return defense; }

    public void setName(String name) { this.name = name; }
    public void setDefense(int defense) { this.defense = defense; }

    @Override
    public Armor clone() {
        return new Armor(this.name, this.defense);
    }

    @Override
    public String toString() {
        return name + " (Защита: " + defense + ")";
    }
}

