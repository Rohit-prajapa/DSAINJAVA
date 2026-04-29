import java.util.Scanner;

public class GpSeries {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n;
        System.out.print("enter the number of terms");
        n=sc.nextInt();

        int a=2;
        for(int i=1; i<=n; i++){
            System.out.println(a);
            a=a*2;
        }
    }
}
