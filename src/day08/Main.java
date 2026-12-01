package day08;

public class Main {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ivan", 50000),
            new Manager("Yan", 45000, 10000),
            new Developer("Das", 150000, 8),
        };
        double total = 0;
        for (Employee e : staff) {
            System.out.println(e.getName() + ": " + e.calcSalary());
            total += e.calcSalary();
        }
        System.out.println("Общий фонд зарплат: " + total);


        Shape[] shapes = {
                new Circle(2),
                new Rectangle(3, 4),
                new Triangle(3, 4, 5)
        };

        for (Shape s : shapes) {
            System.out.printf("%s: площадь=%.2f, периметр=%.2f%n",
                    s.getClass().getSimpleName(), s.area(), s.perimeter());
        }

        Employee e1 = new Employee("Иван", 50000);
        Employee e2 = new Employee("Иван", 50000);
        Employee e3 = new Employee("Мария", 50000);
        Manager  m1 = new Manager("Иван", 50000, 10000);

        System.out.println(e1);

        System.out.println(e1 == e2);
        System.out.println(e1.equals(e2));
        System.out.println(e1.equals(e3));
        System.out.println(e1.equals(m1));
        System.out.println(e1.equals(null));

        Manager m2 = new Manager("Иван", 50000, 10000);
        System.out.println(m1.equals(m2));
    }
}
