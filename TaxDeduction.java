
import java.util.Scanner;

public class TaxDeduction {
        public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double salary;
        System.out.println("enter the employee salary");
        salary=sc.nextDouble();

        double tax;
        System.out.println("enter the tax: ");
        tax=sc.nextDouble();

         double totaltax=0;
        double newsalary;
        if(salary<=30000){
            System.out.println("no tax "+salary);
        }
        else if(salary>=30000 && salary<=700000){
            totaltax=salary*((tax)/100);

            salary=salary-totaltax;
        }
        else{
            salary=salary*((tax)/100);
            salary=salary-totaltax;
        }


        System.out.println("salary after tax is :"+salary);
        System.out.println("tax is : "+totaltax);
        
    }
}
