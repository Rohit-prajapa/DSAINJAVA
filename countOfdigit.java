
import java.util.Scanner;

public class countOfdigit {
    static int countthedigit(int n){
        if(n==1) return 1;
        return countthedigit(n/10)+1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number");
        n=sc.nextInt();

        int c=countthedigit(n);
        System.out.println(c+" ");
    }
}
