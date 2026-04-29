
import java.util.Scanner;

public class GCD {
    static int gcd(int a, int b){
        if(b==0) return a;

        return gcd(b,a%b);
    }
    // static int GCD(int a, int b){
    //    while(a%b!=0){
    //     int rem=a%b;
    //     a=b;
    //     b=rem;
    //    }
    //    return b;
    // }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the 1st number");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd number ");
        b=sc.nextInt();

        int c=gcd(a,b);
        System.out.println(c+" ");
    }
}
