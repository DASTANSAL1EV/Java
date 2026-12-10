package day14;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class EmployeeGrouping {

    record Employee(String name, String department, int salary) {}

    public static Map<String, List<Employee>> groupByDepartment(List<Employee> employees) {
        Map<String, List<Employee>> byDepartment = new TreeMap<>();
        for (Employee e : employees) {
            byDepartment.computeIfAbsent(e.department(), dept -> new ArrayList<>()).add(e);
        }
        return byDepartment;
    }

    public static Map<String, Integer> salaryByDepartment(List<Employee> employees) {
        Map<String, Integer> totals = new TreeMap<>();
        for (Employee e : employees) {
            totals.merge(e.department(), e.salary(), Integer::sum);
        }
        return totals;
    }

    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Анна", "IT", 150_000),
                new Employee("Борис", "Продажи", 90_000),
                new Employee("Вера", "IT", 170_000),
                new Employee("Глеб", "Бухгалтерия", 80_000),
                new Employee("Дина", "Продажи", 95_000)
        );

        Map<String, List<Employee>> groups = groupByDepartment(employees);
        for (Map.Entry<String, List<Employee>> entry : groups.entrySet()) {
            System.out.println(entry.getKey() + " (" + entry.getValue().size() + " чел.):");
            for (Employee e : entry.getValue()) {
                System.out.println("  " + e.name() + ", " + e.salary());
            }
        }

        System.out.println("Фонд зарплаты по отделам: " + salaryByDepartment(employees));
    }
}