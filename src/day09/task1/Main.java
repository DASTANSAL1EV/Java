package day09.task1;

import java.util.List;
public class Main {
    public static void main(String[] args) {
        List<Payable> payables = List.of(
                new Employee("Ivan", 50000),
                new Invoice("01", 14000.3)
        );
        double total = 0;
        for (Payable p : payables) {
            total += p.getPayment();
        }
        System.out.println("Итого " + total);
    }
}
