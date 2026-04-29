import java.util.Scanner;

public class addtwonumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the first name");
        a=sc.nextInt();

        int b;
        System.err.println("enter the second number");
        b=sc.nextInt();
        int c=a+b;
        System.err.println("the sum of the two number is "+c);
    }
}
