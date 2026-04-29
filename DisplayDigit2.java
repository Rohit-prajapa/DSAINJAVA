
import java.util.Scanner;

public class DisplayDigit2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number");
        n=sc.nextInt();

        while(n>0){
            int ld=n%10;
            n=n/10;
            System.out.print(ld+" ");
        }
    }
}
