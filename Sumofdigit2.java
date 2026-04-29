
import java.util.Scanner;

public class Sumofdigit2 {
    static int sumofdigit(int n){
        if(n==1) return 1;
        int ld=n%10;
        n=n/10;
        return sumofdigit(ld-1)+ld;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number");
        n=sc.nextInt();

        int c=sumofdigit(n);
        System.out.print(c+" ");
    }
}
