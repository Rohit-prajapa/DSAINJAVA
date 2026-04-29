
import java.util.Scanner;

public class Displaydigit{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();

        for(int i=1; i<=n; i++){
            System.out.print(i+" ");
        }
    }
}
