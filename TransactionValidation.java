public class TransactionValidation {
    public static void main(String[] args) {
        // verify at step and how the concept of oops is been utilize if it not then define how it can be use at cettain step
        double balance=50000;
        double amount=12000;
        double dailyLimits=15000;

        // step-1 validation

        if(amount>balance){
            System.out.println("Transaction failed: insufficinat balance");
        }
        else if(amount>dailyLimits){
            System.out.println("transaction failed : exceeds daily limits");
        }

        else{
            double charge=0;
            if(amount>10000){
                charge=amount*0.02;
            }

        double totalDEducted=amount+charge;
        double remainingBalance=balance-totalDEducted;


        System.out.println("transaction Approved");
        System.out.println("Charge Applied :"+charge);

        System.out.println("Total Deducted :"+totalDEducted);
        System.out.println("remaining balance:"+remainingBalance);
        }

       
    }
}
