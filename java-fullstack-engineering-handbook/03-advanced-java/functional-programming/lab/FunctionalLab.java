package lab;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class FunctionalLab {
    private FunctionalLab() {}
    public record Order(String customer, int cents, boolean active) {}

    public static List<Order> activeOrders(List<Order> orders) {
        return orders.stream().filter(Order::active)
                .sorted(Comparator.comparing(Order::customer).thenComparingInt(Order::cents))
                .toList();
    }

    public static Map<String, Integer> totals(List<Order> orders) {
        return orders.stream().filter(Order::active).collect(Collectors.groupingBy(
                Order::customer, Collectors.summingInt(Order::cents)));
    }

    public static List<String> labels(List<Order> orders) {
        return orders.stream().filter(Order::active)
                .map(order -> order.customer() + ":" + order.cents()).toList();
    }
}
