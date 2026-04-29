
import java.util.Scanner;

public class FibboNacci {
    static int fibbo(int n){
        if(n==0 || n==1 ) return n;
        return fibbo(n-1)+fibbo(n-2);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number");
        n=sc.nextInt();

        int c=fibbo(n);
        System.out.println(c);
    }
}
