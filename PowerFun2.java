
import java.util.Scanner;

public class PowerFun2 {
    static int powerfun(int a, int b){
        if(b==0) return 1;
        int ans=powerfun(a, b/2);
        if(b%2==0) return ans*ans;
        else return a*ans*ans;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int a;
        System.out.print("enter the base value : ");
        a=sc.nextInt();

        int b;
        System.out.println("enter the power ");
        b=sc.nextInt();

       int c= powerfun(a,b);
       System.out.println(a+" raised to power "+b+" is "+c);
    }
}
