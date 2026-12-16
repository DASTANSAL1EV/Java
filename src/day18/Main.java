package day18;

import java.util.stream.Collectors;
import java.util.*;

public class Main {
    record Employee(Long id, String name, String department, double salary) {}

    enum Status {ACTIVE, EXPIRED, REVOKED}

    record CertificateDto(Long id, String title, Status status) {}

    public static void main(String[] args) {
        List<Employee> employees = List.of(
          new Employee(1L, "Анна", "IT", 150_000),
                new Employee(2L, "Борис", "IT", 120_000),
                new Employee(3L, "Вера", "HR", 80_000),
                new Employee(4L, "Глеб", "HR", 100_000),
                new Employee(5L, "Дина", "Sales", 95_000),
                new Employee(6L, "Егор", "Sales", 130_000)
        );

        List<CertificateDto> certificates = List.of(
          new CertificateDto(1L, "Java", Status.ACTIVE),
                new CertificateDto(2L, "SQL", Status.EXPIRED),
                new CertificateDto(3L, "Spring", Status.ACTIVE),
                new CertificateDto(4L, "Git", Status.REVOKED)
        );

        Map<String, Double> avgSalary = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.averagingDouble(Employee::salary)));
        System.out.println("18.1: " + avgSalary);

        Map<String, Long> countByDept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.counting()));
        System.out.println("18.2: " + countByDept);

        List<Employee> top3 = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::salary).reversed())
                .limit(3)
                .toList();
        System.out.println("18.3: " + top3);

        Map<Boolean, List<Employee>> bySalary = employees.stream()
                .collect(Collectors.partitioningBy(e -> e.salary() > 100_000));
        System.out.println("18.4: " + bySalary);

        List<Employee> copy = new ArrayList<>(employees);
        copy.add(new Employee(1L, "Анна-2", "IT", 150_000));

        try {
            copy.stream()
                    .collect(Collectors.toMap(Employee::id, Employee::name));
        } catch (IllegalStateException e) {
            System.out.println("18.5 ошибка: " + e.getMessage());
        }

        Map<Long, String> names = copy.stream()
                .collect(Collectors.toMap(
                        Employee::id,
                        Employee::name,
                        (first, second) -> first));
        System.out.println("18.5: " + names);

        String allNames = employees.stream()
                .map(Employee::name)
                .collect(Collectors.joining(", "));
        System.out.println("18.6: " + allNames);

        Map<Status, Long> byStatus = certificates.stream()
                .collect(Collectors.groupingBy(
                        CertificateDto::status,
                        () -> new EnumMap<>(Status.class),
                        Collectors.counting()));
        System.out.println("18.7: " + byStatus);
    }
}
