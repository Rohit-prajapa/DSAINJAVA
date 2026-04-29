
import java.util.Scanner;

public class GDCoftwoNumber {
    static int GCD(int a, int b){
        if(a==b){
            return a;
        }
        else if(a>b){
            return GCD(a-b, b);
        }
        else
            return GCD(a,b-a);
    }
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int m;
    System.out.println("enter the 1st number: ");
    m=sc.nextInt();

    int n;
    System.out.println("enter the 2nd number :");
    n=sc.nextInt();

    System.out.println(GCD(m,n));
    }
}
