import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", "IT", 60000),
                new Employee(2, "Bob", "Finance", 45000),
                new Employee(3, "Charlie", "IT", 70000),
                new Employee(4, "David", "HR", 40000),
                new Employee(5, "Eva", "Finance", 80000)
        );


        List<Employee> highEarners = employees.stream()
                .filter(e -> e.getSalary() > 50000)
                .collect(Collectors.toList());
        System.out.println("\nEmployees with salary > 50000 → " + highEarners);


        List<String> namesUpper = employees.stream()
                .map(e -> e.getName().toUpperCase())
                .collect(Collectors.toList());
        System.out.println("\nNames in uppercase → " + namesUpper);


        Map<String, List<Employee>> groupedByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println("\nGrouped by department → " + groupedByDept);


        List<Employee> sortedBySalary = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .collect(Collectors.toList());
        System.out.println("\nSorted by salary → " + sortedBySalary);


        double averageSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);
        System.out.println("\nAverage salary → " + averageSalary);

        Optional<Employee> firstEmployee = employees.stream().findFirst();
        firstEmployee.ifPresent(e -> System.out.println("\nFirst employee (Optional) → " + e));

        BonusCalculator bonusCalc = salary -> salary * 1.10;

        System.out.println("\nBonus salaries printed →");
        employees.forEach(e -> {
            double updatedSalary = bonusCalc.calculate(e.getSalary());
            System.out.println(e.getName() + ": " + updatedSalary);
        });
    }
}