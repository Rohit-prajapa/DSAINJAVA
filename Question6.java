
import java.util.Scanner;

public class Question6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the age of the student ");
        n=sc.nextInt();

        if(n>=18 && n<=55){
            System.out.println("student is young");
        }
        else{
            System.out.println("student is not young ");
        }
    }
}
