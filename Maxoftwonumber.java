
import java.util.Scanner;

public class Maxoftwonumber {
    static int max(int a, int b){
        if(a>b)
            return  a;
        else return b;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int a;
        System.out.println("enter the 1st number : ");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd number: ");
        b=sc.nextInt();

        int c=max(a,b);
        System.out.println(c);
    }
}
