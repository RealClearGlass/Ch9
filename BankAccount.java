public class BankAccount {
    public static void main(String[] args) {
        Account account = new Account(1122, 20000);

        Account.setAnnualInterestRate(4.5);

        account.withdraw(2500);
        account.deposit(3000);

        System.out.printf("Account balance: $%.2f%n", account.getBalance());
        System.out.printf("Monthly interest: $%.2f%n", account.getMonthltInterest());
        System.out.println("Account created on: " + account.getDateCreated());
    }
}
