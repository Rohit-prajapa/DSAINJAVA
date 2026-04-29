
import java.util.Scanner;

public class GradeForMarks {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the marks of the student ");
        n=sc.nextInt();

        if(n>=90){
            System.out.println("Grade is :A");
        }
        else if(n>=80){
        System.out.println("Grade is : B");
        }
        else if(n>=60){
            System.out.println("Grade is :C");
        }
        else if(n>=50){
            System.out.println("Grade is : D");
        }
        else{
            System.out.println("Grade is : E");
        }
    }
}
