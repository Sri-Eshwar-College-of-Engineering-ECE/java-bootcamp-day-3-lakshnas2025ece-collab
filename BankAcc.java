
public class BankAcc {
	int accountNumber;
    double balance;

    static String bankName = "State Bank";

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Bank Name: " + bankName);
        System.out.println();
    }

    public static void main(String[] args) {
        BankAccount a1 = new BankAccount();
        a1.accountNumber = 1001;
        a1.balance = 25000;

        BankAccount a2 = new BankAccount();
        a2.accountNumber = 1002;
        a2.balance = 35000;

        a1.display();
        a2.display();
    }

}
