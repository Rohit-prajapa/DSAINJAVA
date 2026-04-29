
import java.util.Scanner;

public class MaxOfThree {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the value f A");
        a=sc.nextInt();

        int b;
        System.out.println("enter the value of b");
        b=sc.nextInt();

        int c;
        System.out.println("enter the value of c");
        c=sc.nextInt();

        if(a>b && a>c){
            System.out.println("a is greater number");
        }
        else if(b>c){
            System.out.println("b is greater number");
        }
        else{
            System.out.println("c is greater number");
        }
    }
}
