import java.sql.Timestamp;
import java.util.*;

class Vehicle {
    String number;
    int speed;
    boolean signalJump;
    String area;
    Timestamp time;

    Vehicle(String number, int speed, boolean signalJump, String area) {
        this.number = number;
        this.speed = speed;
        this.signalJump = signalJump;
        this.area = area;
        this.time = new Timestamp(System.currentTimeMillis());
    }
}

public class traffic2{
    public static void main(String[] args) {

        List<Vehicle> list = Arrays.asList(
            new Vehicle("MH12AB1234", 90, true, "Pune"),
            new Vehicle("DL01CD5678", 45, false, "Delhi"),
            new Vehicle("KA05EF1111", 80, true, "Bangalore")
        );

        // Overspeed vehicles with timestamp
        System.out.println("Overspeed Vehicles:");
        list.stream()
            .filter(v -> v.speed > 70)
            .forEach(v ->
                System.out.println(
                    v.number + " | Speed: " + v.speed +
                    " | Time: " + v.time
                )
            );

        // Signal Jump Vehicles with timestamp
        System.out.println("\nSignal Jump Vehicles:");
        list.stream()
            .filter(v -> v.signalJump)
            .forEach(v ->
                System.out.println(
                    v.number + " | Area: " + v.area +
                    " | Time: " + v.time
                )
            );
    }
}