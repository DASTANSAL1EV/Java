package day07;
public class Main {

    public static void main(String[] args) {

        BankAccount account1 = new BankAccount(1000);
        BankAccount account2 = new BankAccount(500);

        account1.deposit(500);
        account1.withdraw(300);
        account1.withdraw(2000);

        System.out.println("Баланс: " + account1.getBalance());

        System.out.println(
                "Создано счетов: " + BankAccount.getAccountsCreated()
        );

        System.out.println(MathUtils.isPrime(17));
        System.out.println(MathUtils.isPrime(20));

        System.out.println(MathUtils.gcd(24, 18));

        System.out.println(Library.canTakeBooks(2, 1));
        System.out.println(Library.canTakeBooks(2, 2));
    }
}
