package practice5.Prototype;

public class Main {
    public static void main(String[] args) {
        //Оригинальный персонаж
        Character warrior = new Character("Воин", 100, 20, 10, 5);
        warrior.setWeapon(new Weapon("Меч", 15));
        warrior.setArmor(new Armor("Кольчуга", 10));
        warrior.addSkill(new Skill("Удар мечом", "физическая", 10));
        warrior.addSkill(new Skill("Боевой клич", "магическая", 5));

        System.out.println("=== Оригинал ===");
        System.out.println(warrior);

        // Клонируем персонажа
        Character warriorClone = warrior.clone();
        warriorClone.setWeapon(new Weapon("Секира", 20)); // меняем только оружие клона
        warriorClone.addSkill(new Skill("Сильный удар", "физическая", 15));

        System.out.println("\n=== Клон ===");
        System.out.println(warriorClone);

        System.out.println("\n=== Проверка оригинала (должен быть без изменений) ===");
        System.out.println(warrior);
    }
}
