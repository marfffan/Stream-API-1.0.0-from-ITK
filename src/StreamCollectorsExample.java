import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamCollectorsExample {
    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order("Laptop", 1200.0),
                new Order("Smartphone", 800.0),
                new Order("Laptop", 1500.0),
                new Order("Tablet", 500.0),
                new Order("Smartphone", 900.0)
        );

        // 1.Создайте список заказов с разными продуктами и их стоимостями.
        List<Map.Entry<String, Double>> top3Products = orders.stream()
                // 2.Группируйте заказы по продуктам.3.Группируйте заказы по продуктам. Используем колектор в нашем случае будет мапа
                .collect(Collectors.groupingBy(
                        Order::getProduct,
                        Collectors.summingDouble(Order::getCost)
                ))
                .entrySet().stream()
                // 4.Отсортируйте продукты по убыванию общей стоимости.
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                // 5.Выберите три самых дорогих продукта.
                .limit(3)
                // Используем колектор в нашем случае tolist
                .collect(Collectors.toList());

        // 6.Выведите результат: список трех самых дорогих продуктов и их общая стоимость.
        System.out.println("Три самых дорогих продукта и их общая стоимость:");
        top3Products.forEach(entry ->
                System.out.printf("%s: %.2f%n", entry.getKey(), entry.getValue())
        );
    }
}
