public class ATM {

    // Initial balance
    private double balance = 1000;

    // Deposit method
    public void deposit(double amount) {

        if(amount > 0) {
            balance += amount;
            System.out.println(amount + " deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw method
    public boolean withdraw(double amount) {

        if(amount <= balance && amount > 0) {
            balance -= amount;
            System.out.println(amount + " withdrawn successfully.");
            return true;
        }

        System.out.println("Insufficient balance.");
        return false;
    }

    // Check balance method
    public double checkBalance() {
        return balance;
    }

    // Main method for smoke testing
    public static void main(String[] args) {

        ATM atm = new ATM();

        // Initial balance
        System.out.println("Initial Balance: " + atm.checkBalance());

        // TC005 - Withdraw test
        System.out.println("\nWithdraw Test");
        boolean withdrawResult = atm.withdraw(600);

        if(withdrawResult) {
            System.out.println("Remaining Balance: " + atm.checkBalance());
        }

        // TC006 - Deposit test
        System.out.println("\nDeposit Test");
        atm.deposit(600);
        System.out.println("Updated Balance: " + atm.checkBalance());

        // TC007 - Check balance test
        System.out.println("\nBalance Inquiry Test");
        System.out.println("Current Balance: " + atm.checkBalance());
    }
}