
import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of element: ");
        n=sc.nextInt();
     if(n<=1){
            System.out.println("neither prime nor composite number");
            return;
        }

        boolean flag=false;
        for(int i=2; i<=n/2; i++){
            if(n%i==0){
                flag=true;
            break;
            }
        }
        if(flag==true){
            System.out.println("it is not prime number");
        }
        else {
            System.out.println("it is a prime number: ");
        }
    }
}
