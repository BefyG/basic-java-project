
package banking;

public class Main {

    public static void main(String[] args) {

        BankAccount account1 = new BankAccount(
            "ACC001", "John", "Savings", 5000
        );

        BankAccount account2 = new BankAccount(
            "ACC002", "Mary", "Current", 10000
        );

        BankAccount account3 = new BankAccount();

        System.out.println("===== ACCOUNT 1 =====");
        account1.displayAccountDetails();

        System.out.println("\n===== ACCOUNT 2 =====");
        account2.displayAccountDetails();

        System.out.println("\n===== GETTERS =====");
        System.out.println("Account Holder: " + account1.getAccountHolder());
        System.out.println("Balance: " + account1.getBalance());

        System.out.println("\n===== SETTERS =====");
        account1.setAccountHolder("John Smith");
        account1.setAccountType("Current");
        account1.displayAccountDetails();

        System.out.println("\n===== DEPOSIT =====");
        account1.deposit(2000);

        System.out.println("\n===== WITHDRAWAL =====");
        account1.withdraw(1000);

        System.out.println("\n===== INVALID TRANSACTIONS =====");
        account1.deposit(-500);
        account1.withdraw(50000);
        account1.withdraw(-200);

        System.out.println("\n===== DEFAULT CONSTRUCTOR =====");
        account3.displayAccountDetails();

    }

}
