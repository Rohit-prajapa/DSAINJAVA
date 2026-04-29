class Account {
    private double balance;
    private double dailyLimit;

    public Account(double balance, double dailyLimit) {
        this.balance = balance;
        this.dailyLimit = dailyLimit;
    }

    public double getBalance() {
        return balance;
    }

    public double getDailyLimit() {
        return dailyLimit;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }
}
class Transaction {

    public void process(Account account, double amount) {

        System.out.println("Processing transaction of ₹" + amount);

        if (amount > account.getBalance()) {
            System.out.println("Sorry! You do not have enough balance.");
            return;
        }

        if (amount > account.getDailyLimit()) {
            System.out.println("Transaction denied! Daily withdrawal limit crossed.");
            return;
        }

        double charge = 0;

        if (amount > 10000) {
            charge = amount * 0.02;
            System.out.println("Extra service charge applied: ₹" + charge);
        }

        double totalAmount = amount + charge;

        account.withdraw(totalAmount);

        System.out.println("Transaction successful.");
        System.out.println("Amount Withdrawn: ₹" + amount);
        System.out.println("Total Deducted: ₹" + totalAmount);
        System.out.println("Available Balance: ₹" + account.getBalance());
    }
}

public class main {
    public static void main(String[] args) {

        Account customer = new Account(50000, 15000);

        Transaction t = new Transaction();

        t.process(customer, 12000);
    }
}