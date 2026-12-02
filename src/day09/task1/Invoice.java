package day09.task1;

public class Invoice implements Payable {
    private final String number;
    private final double amount;

    public Invoice(String number, double amount) {
        this.number = number;
        this.amount = amount;
    }

    @Override
    public double getPayment() {
        return amount;
    }
}
