import java.util.*;
import java.util.stream.Collectors;

class Order {
    int id;
    String name;
    double amout;
    double rating;
    double distance;

    public Order(int id, String name, double amout, double rating, double distance) {
        this.id = id;
        this.amout = amout;
        this.name = name;
        this.distance = distance;
        this.rating = rating;
    }
}

public class OrderProcessing {
    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(
            new Order(1, "rohit", 600, 4.5, 3),
            new Order(2, "rahul", 700, 4, 3.5),
            new Order(3, "satyam", 800, 3, 4),
            new Order(4, "ankit", 400, 3.5, 2)
        );

        List<String> result = orders.stream()
            .filter(o -> o.amout > 500 && o.rating >= 4)
            .map(o -> {
                double discount = (o.distance < 5) ? 0.10 : 0.05;
                double finalamount = o.amout - (o.amout * discount);
                return o.id + " -> " + o.name + " -> " + finalamount;
            })
            .collect(Collectors.toList());

        System.out.println(result);
    }
}