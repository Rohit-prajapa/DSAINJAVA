
import java.util.Scanner;

public class Print1ton2 {
    static void print1ton(int x, int n){
        if(x>n) return;
        System.out.print(x+" ");
        print1ton(x+1,n);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number ");
        n=sc.nextInt();

        print1ton(1,n);

    }
}
