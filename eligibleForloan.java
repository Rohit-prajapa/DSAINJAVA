// public class eligibleForloan {
//     public static void main(String[] args) {
//         int salary=250000;
//         int credit_score=700;
//         int age=30;

//         if((salary>=250000) && (credit_score>=700 && credit_score==0) &&( age>=21 && age<=60)){
//             System.out.println("LoanApprove: ");
//         }
//         else{
//             System.out.println("LoanNotApprove");
//         }
//     }
// }


public class eligibleForloan {
    public static void main(String[] args) {

        int salary = 250000;
        int credit_score = 0;   
        int age = 30;

        if (salary < 0) {
            System.out.println("Invalid Salary");

        }
         else if (age < 21 || age > 60) {
            System.out.println("Not Eligible");

        } 
        else if (credit_score == 0) {   
            if (salary >= 250000) {
                System.out.println("Loan Approve ");
            } 
            else {
                System.out.println("Loan Not Approve");
            }

        } 
        else if (salary >= 250000 && credit_score >= 700) {
            System.out.println("Loan Approve");

        } 
        else {
            System.out.println("Loan Not Approve");
        }
    }
}
