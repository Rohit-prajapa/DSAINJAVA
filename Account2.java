class Account{
    private String Acc_no;
    private String name;
    private String address;
    private String ph_no;
    private String dob;

    public Account(String Acc_no, String name){
        this.Acc_no=Acc_no;
        this.name=name;
    }

    public Account(String Acc_no, String name, String address, String ph_no, String dob){
        this.Acc_no=Acc_no;
        this.name=name;
        this.address=address;
        this.dob=dob;
        this.ph_no=ph_no;
    }

    public String getAcc_no(){
        return Acc_no;
    }

    public String getName(){
        return name;
    }

    public String getaddress(){
        return address;
    }
    public String getPh_no(){
        return ph_no;
    }
  public String dob(){
    return dob;
  }
   public void display() {
        System.out.println("Account No: " + Acc_no);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Phone: " + ph_no);
        System.out.println("DOB: " + dob);
    }
}
class SavingAccount extends Account{
    private double balance;

public SavingAccount(String Acc_no, String name, String address, String Ph_no,String dob, double balance){
    super(Acc_no, name, address, Ph_no, dob); 
    this.balance=balance;
}
public void deposite(double amount){
    balance=balance+amount;
}

public void withdraw(double amount){
    if(amount<=balance)
        balance=balance-amount;
    else
        System.out.println("ensufficient balance:");
}
}

class LoanAccount extends Account {
    private double loanAmount;

    public LoanAccount(String accNo, String name, String address,
                       String phNo, String dob, double loanAmount) {

        super(accNo, name, address, phNo, dob);
        this.loanAmount = loanAmount;
    }

    public void payEMI(double amount) {
        loanAmount -= amount;
    }

    public void showLoan() {
        System.out.println("Remaining Loan: " + loanAmount);
    }
}
public class Account2 {
public static void main(String[] args) {

  }
}
