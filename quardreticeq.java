
import java.util.Scanner;

public class quardreticeq {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the value of a");
        a=sc.nextInt();

        int b;
        System.out.println("enter the value of b");
        b=sc.nextInt();

        int c;
        System.out.println("enter the value of c");
        c=sc.nextInt();

        double r1=(-b+Math.sqrt(b*b-4*a*c))/(2*a);
        double r2= (-b-Math.sqrt(b*b-4*a*c))/(2*a);

        System.out.println("roots of the equation is "+r1+" "+r2);
    }
}
