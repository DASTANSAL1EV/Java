package day08;
import java.util.Objects;

    public class Employee {
        private final String name;
        private final double baseSalary;

        public Employee(String name, double baseSalary) {
            this.name = name;
            this.baseSalary = baseSalary;
        }

        public String getName() {
            return name;
        }

        public double getBaseSalary() {
            return baseSalary;
        }
        public double calcSalary() {
            return baseSalary;
        }

        @Override
        public String toString() {
            return "Employee{name='" + name + "', baseSalary=" + baseSalary +"}";
        }
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Employee other = (Employee) o;
            return Double.compare(baseSalary, other.baseSalary) == 0
                    && Objects.equals(name, other.name);
        }
        @Override
        public int hashCode() {
            return Objects.hash(name, baseSalary);
        }
    }