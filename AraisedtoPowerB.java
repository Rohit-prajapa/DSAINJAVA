import java.util.Scanner;

public class AraisedtoPowerB {
    static int powerfun(int a, int b){
        if(b==0) return 1;
       return a*powerfun(a, b-1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.print("enter the base value");
        a=sc.nextInt();

        int b;
        System.out.print("enter the exponand value ");
        b=sc.nextInt();

        int c=powerfun(a,b);
        System.out.println(a+" raised to power "+b+" is "+c);
       
    }
}
