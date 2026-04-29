
import java.util.Scanner;

public class GCD2 {
    static int GCD(int a,int b){
        while(a!=b){
            if(a>b) a=a-b;
            else b=b-a;
        }
        return a;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the 1st number: ");
        n=sc.nextInt();

        int m;
        System.out.println("enter the 2nd number: ");
        m=sc.nextInt();

        System.out.println(GCD(m,n));
    }
}
