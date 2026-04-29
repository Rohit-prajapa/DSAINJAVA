import java.util.*;
import java.util.stream.Collectors;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
}

public class TaxDetaction {
    public static void main(String[] args) {

        List<Employee> list = Arrays.asList(
                new Employee(1, "Rohit", 25000),
                new Employee(2, "Rahul", 45000),
                new Employee(3, "Ankit", 70000),
                new Employee(4, "Satyam", 90000)
        );

        List<String> result = list.stream()
                .map(emp -> {
                    double tax;

                    if (emp.salary <= 30000)
                        tax = 0;
                    else if (emp.salary <= 50000)
                        tax = emp.salary * 0.10;
                    else if (emp.salary <= 80000)
                        tax = emp.salary * 0.20;
                    else
                        tax = emp.salary * 0.30;

                    double finalSalary = emp.salary - tax;

                    return emp.id + " " + emp.name +
                            " Tax = " + tax +
                            " Final Salary = " + finalSalary;
                })
                .collect(Collectors.toList());

        result.forEach(System.out::println);
    }
}