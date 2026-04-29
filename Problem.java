import java.util.Optional;

public class Problem {
    public static void main(String[] args) {
        Optional<String> name = Optional.ofNullable("rohit");
   System.out.println(name.orElse("Default name"));
    }
}
