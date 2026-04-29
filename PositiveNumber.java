
import java.util.Scanner;

public class PositiveNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number ");
        n=sc.nextInt();
        if(n>=0){
            System.out.println("it is positive number");
        }
        else{
            System.out.println("it is negative number");
        }
    }
}
