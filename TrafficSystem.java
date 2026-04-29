import java.util.*;
import java.util.stream.*;

class Vehicle {
    String number;
    int speed;
    boolean signalJump;
    String area;

    Vehicle(String number, int speed, boolean signalJump, String area) {
        this.number = number;
        this.speed = speed;
        this.signalJump = signalJump;
        this.area = area;
    }
}

public class TrafficSystem {
    public static void main(String[] args) {

        List<Vehicle> list = Arrays.asList(
            new Vehicle("MH12AB1234", 90, true, "Pune"),
            new Vehicle("DL01CD5678", 45, false, "Delhi"),
            new Vehicle("KA05EF1111", 80, true, "Bangalore"),
            new Vehicle("MH14XY2222", 50, false, "Pune")
        );

        // Overspeed vehicles
        System.out.println("Overspeed Vehicles:");
        list.stream()
            .filter(v -> v.speed > 70)
            .forEach(v -> System.out.println(v.number));

        // Signal Jump Vehicles
        System.out.println("\nSignal Jump Vehicles:");
        list.stream()
            .filter(v -> v.signalJump)
            .forEach(v -> System.out.println(v.number));

        // Traffic Count Area Wise
        System.out.println("\nTraffic Count:");
        Map<String, Long> areaCount = list.stream()
            .collect(Collectors.groupingBy(v -> v.area, Collectors.counting()));

        areaCount.forEach((area, count) ->
            System.out.println(area + " : " + count));

        // Final Report
        System.out.println("\nReport Generated Successfully");
    }
}