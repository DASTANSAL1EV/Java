package day08;
import java.util.Objects;

public class Developer extends Employee {
    private static final double OVERTIME_RATE = 500;
    private final int overtimeHours;

    public Developer(String name, double baseSalary, int overtimeHours){
        super(name, baseSalary);
        this.overtimeHours = overtimeHours;
    }

    public int getOvertimeHours() {
        return overtimeHours;
    }

    @Override
    public double calcSalary() {
        return super.calcSalary() + overtimeHours + OVERTIME_RATE;
    }
    @Override
    public String toString() {
        return "Developer{name='" + getName() + "', baseSalary=" + getBaseSalary() + ", overtimeHours=" + overtimeHours +"}";
    }
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Developer other = (Developer) o;
        return overtimeHours == other.overtimeHours;
    }
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), overtimeHours);
    }
}
