package org.learning;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Employee {


        public static void main(String[] args) {
            // --- 1. Simulate getting employee records after a DB call ---
            // In a real application, this list would be populated from your database
            // using JDBC, JPA (Hibernate), etc.
            List<Employe> allEmployees = new ArrayList<>();
            allEmployees.add(new Employe("Alice", 30, "HR", 60000));
            allEmployees.add(new Employe("Frank", 35, "HR", 60000));
            allEmployees.add(new Employe("Alert", 40, "TechLead", 80000));
            allEmployees.add(new Employe("Babe", 35, "TechManager", 90000));
            allEmployees.add(new Employe("Bob", 25, "Engineering", 75000));
            allEmployees.add(new Employe("Charlie", 30, "Engineering", 80000));
            allEmployees.add(new Employe("David", 35, "Sales", 70000));
            allEmployees.add(new Employe("Eve", 25, "HR", 58000));
            allEmployees.add(new Employe("Frank", 40, "Marketing", 90000));
            allEmployees.add(new Employe("Grace", 30, "Sales", 65000));


            // --- 2. Group employees by age using Streams API ---
            Map<Integer, List<Employe>> employeesByAge = allEmployees.stream()
                    .collect(Collectors.groupingBy(Employe::getAge));

            // --- 3. Print the grouped results ---
            System.out.println("Employees Grouped by Age:");
            employeesByAge.forEach((age, employeeList) -> {
                System.out.println("Age " + age + ":");
                employeeList.forEach(employe -> System.out.println("  - " + employe.getName() + " (" + employe.getDepartment() + ")"));
                System.out.println(); // Add an empty line for readability
            });

            // --- Optional: Get counts per age group ---
            System.out.println("\n--- Counts per Age Group ---");
            Map<Integer, Long> countByAge = allEmployees.stream()
                    .collect(Collectors.groupingBy(Employe::getAge, Collectors.counting()));

            countByAge.forEach((age, count) -> {
                System.out.println("Age " + age + ": " + count + " employees");
            });

            // --- Optional: Get average salary per age group ---
            System.out.println("\n--- Average Salary per Age Group ---");
            Map<Integer, Double> avgSalaryByAge = allEmployees.stream()
                    .collect(Collectors.groupingBy(Employe::getAge,
                            Collectors.averagingDouble(Employe::getSalary)));

            avgSalaryByAge.forEach((age, avgSalary) -> {
                System.out.printf("Age %d: Average Salary = %.2f%n", age, avgSalary);
            });
        }


}
 class Employe{

    private String name;
    private int age;
    private String department;
    private double salary;
    // ... other fields

    public Employe(String name, int age, String department, double salary) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employe{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }
}



