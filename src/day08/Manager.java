package day08;
import java.util.Objects;

public class Manager extends Employee {
    private final double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    @Override
    public double calcSalary() {
        return super.calcSalary() + bonus;
    }
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Manager other = (Manager) o;
        return Double.compare(bonus, other.bonus) == 0;
    }
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), bonus);
    }
}
