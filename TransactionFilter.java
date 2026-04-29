import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Transaction {
    int id;
    String type;
    double amount;

    public Transaction(int id, String type, double amount) {
        this.id = id;
        this.type = type;
        this.amount = amount;
    }

    public String toString() {
        return id + " " + type + " " + amount;
    }
}

public class TransactionFilter {
    public static void main(String[] args) {

        List<Transaction> list = Arrays.asList(
            new Transaction(101, "Credit", 5000),
            new Transaction(102, "Debit", 2000),
            new Transaction(103, "Credit", 8000),
            new Transaction(104, "Debit", 1000)
        );

        Predicate<Transaction> highAmount = t -> t.amount > 3000;

        List<Transaction> result = list.stream()
                .filter(highAmount)
            .collect(Collectors.toList());

        result.forEach(System.out::println);
    }
}