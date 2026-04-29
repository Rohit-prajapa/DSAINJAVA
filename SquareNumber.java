
import java.util.Scanner;

public class SquareNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n;
        System.out.println("enter the number of row");
        n=sc.nextInt();

        int m;
        System.out.println("enter the number of column: ");
        m=sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int  j=1; j<=m; j++){
                System.out.print(i+j+" ");
            }
            System.out.println();
        }
    }
}
