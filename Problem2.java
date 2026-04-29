import java.util.*;

public class Problem2 {
    public static void main(String[] args) {
        List<Integer> list = List.of(4, 5);
        int sum = list.stream()
                      .reduce(0, (a, b) -> a+ b);
        System.out.println(sum); 
    }
}
