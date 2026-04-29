
import java.util.Scanner;

public class GPSeries2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the first terms:");
        a=sc.nextInt();

        int r;
        System.out.println("enter the common ration: ");
        r=sc.nextInt();

        int n;
        System.out.println("enter the number of terms: ");
        n=sc.nextInt();

        int b=a;
        for(int i=1; i<=n; i++){
            System.out.println(b);
            b=b*r;
        }
    }
}
