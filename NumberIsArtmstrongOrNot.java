
import java.util.Scanner;

public class NumberIsArtmstrongOrNot {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         int n;
         System.out.println("enter the number");
         n=sc.nextInt();

           int m=n;
         int sum=0;
         while(n>0){
            int ld=n%10;
            sum=sum+ld*ld*ld;
            n=n/10;
         }
         System.out.println(sum);
         if(sum==m){
            System.out.println("Armstrong number");
         }
         else{
            System.out.println("it is not Armstrong number");
         }
    }

}
