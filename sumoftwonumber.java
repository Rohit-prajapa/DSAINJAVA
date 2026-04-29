
import java.util.Scanner;

public class sumoftwonumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the first number");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd number");
        b=sc.nextInt();

        System.out.println("the sum of "+a+" and "+b+" is "+(a+b));
    }
}
