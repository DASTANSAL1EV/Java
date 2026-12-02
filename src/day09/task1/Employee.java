package day09.task1;

public class Employee implements Payable {
    private final String name;
    private final double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    @Override
    public double getPayment() {
        return salary;
    }
}
