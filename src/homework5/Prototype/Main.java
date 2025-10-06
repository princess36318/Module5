package homework5.Prototype;

public class Main {
    public static void main(String[] args) {
        // Создаём шаблон заказа
        Order baseOrder = new Order(1500, "Карта VISA");
        baseOrder.addProduct(new Product("Ноутбук Lenovo", 350000, 1));
        baseOrder.addProduct(new Product("Мышь Logitech", 15000, 1));
        baseOrder.setDiscount(new Discount("Сезонная скидка", 10));

        System.out.println("=== Оригинальный заказ ===");
        System.out.println(baseOrder);

        // Клонируем и изменяем параметры
        Order newOrder = baseOrder.clone();
        newOrder.addProduct(new Product("Наушники Sony", 25000, 1)); // добавили товар
        newOrder.setDiscount(new Discount("Промокод", 15)); // заменили скидку
        System.out.println("=== Клонированный заказ (изменённый) ===");
        System.out.println(newOrder);

        // Проверка: изменения не влияют на оригинал
        System.out.println("=== Проверка: оригинал не изменился ===");
        System.out.println(baseOrder);
    }
}
