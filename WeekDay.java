
import java.util.Scanner;

public class WeekDay {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n;
        System.out.println("enter the week day: ");
        n=sc.nextInt();
        if(n==1){
            System.out.println("it is monday");
        }
        else if(n==2){
            System.out.println("it is tuesday");
        }
        else if(n==3){
            System.out.println("it is wednesday");
        }
        else if(n==4){
            System.out.println("it is thrusday");
        }
        else if(n==5){
            System.out.println("it is friday");
        }
        else if(n==6){
            System.out.println("it is saturday");
        }
        else{
            System.out.println("it is sunday");
        }
    }
}
