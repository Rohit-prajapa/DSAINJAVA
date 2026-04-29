
import java.util.Scanner;

public class heroienformula {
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

        double s=(a+b+c)/2;
        double area =Math.sqrt(s*(s-a)*(s-b)*(s-c));
        System.out.println("the area of the triangle is "+area);
    }
    
}
