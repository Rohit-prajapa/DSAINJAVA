
import java.util.Scanner;

public class ExceptionDemo {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int a;
        System.out.println("enter the first number : ");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd number : ");
        b=sc.nextInt();

        int c;

        try{ 
            c=a/b;
        System.out.println(c);
        }
        catch(ArithmeticException e){
            System.out.println("demonator should not be zero: try again");
        }
        System.out.println("bye");
    }
}
