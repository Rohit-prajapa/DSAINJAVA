
import java.util.Scanner;

public class Prectics7 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        int a;
        System.out.print("enter the first number:");
        a=sc.nextInt();

        int d;
        System.out.print("enter the common diff of Ap:");
        d=sc.nextInt();

        int n;
        System.out.print("enter the number of terms:");
        n=sc.nextInt();

        int b=a;
        for(int i=1; i<=n; i++){
            System.out.println(b);
            b=b+d;
        }
    }
}
