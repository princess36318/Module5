package practice5.Prototype;

import java.util.ArrayList;
import java.util.List;

public class Character implements IPrototype<Character> {
    private String name;
    private int health;
    private int strength;
    private int agility;
    private int intelligence;

    private Weapon weapon;
    private Armor armor;
    private List<Skill> skills = new ArrayList<>();

    public Character(String name, int health, int strength, int agility, int intelligence) {
        this.name = name;
        this.health = health;
        this.strength = strength;
        this.agility = agility;
        this.intelligence = intelligence;
    }

    public void setWeapon(Weapon weapon) { this.weapon = weapon; }
    public void setArmor(Armor armor) { this.armor = armor; }
    public void addSkill(Skill skill) { this.skills.add(skill); }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getStrength() { return strength; }
    public int getAgility() { return agility; }
    public int getIntelligence() { return intelligence; }
    public Weapon getWeapon() { return weapon; }
    public Armor getArmor() { return armor; }
    public List<Skill> getSkills() { return skills; }

    @Override
    public Character clone() {
        Character cloned = new Character(this.name, this.health, this.strength, this.agility, this.intelligence);
        if (this.weapon != null) cloned.setWeapon(this.weapon.clone());
        if (this.armor != null) cloned.setArmor(this.armor.clone());

        // Глубокое клонирование списка способностей
        for (Skill skill : this.skills) {
            cloned.addSkill(skill.clone());
        }

        return cloned;
    }

    @Override
    public String toString() {
        return "Персонаж: " + name +
                "\nHP: " + health + ", Сила: " + strength + ", Ловкость: " + agility + ", Интеллект: " + intelligence +
                "\nОружие: " + (weapon != null ? weapon : "нет") +
                "\nБроня: " + (armor != null ? armor : "нет") +
                "\nСпособности: " + (skills.isEmpty() ? "нет" : skills);
    }
}
