
import java.util.Scanner;

public class areaogftriangle2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double base;
        System.out.println("enter the base value");
        base=sc.nextDouble();

        double height;
        System.out.println("enter the height of triangle");
        height=sc.nextDouble();
        
        double area=0.5*base*height;
        System.out.println("the area of the trianngle is "+area);

        sc.close();
    }
}
