package day07;


public class BankAccount {

    private double balance;

    private static int accountsCreated = 0;

    public BankAccount(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }

        accountsCreated++;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Пополнение: " + amount);
        } else {
            System.out.println("Сумма должна быть больше 0");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Сумма должна быть больше 0");
        } else if (amount > balance) {
            System.out.println("Недостаточно средств!");
        } else {
            balance -= amount;
            System.out.println("Снято: " + amount);
        }
    }

    public double getBalance() {
        return balance;
    }

    public static int getAccountsCreated() {
        return accountsCreated;
    }
}

