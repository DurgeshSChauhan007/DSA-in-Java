import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class EmployeeManager {
    // Class to represent an employee
    static class Employee {
        String name;
        double salary;

        Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return name + "($" + salary + ")";
        }
    }

    public static void main(String[] arr) {
        // Create an ArrayList for employees
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Alice", 50000));
        employees.add(new Employee("Bob", 60000));
        employees.add(new Employee("Charlie", 45000));

        // Display all employees
        System.out.println("Employee List:");
        employees.forEach(employee -> System.out.println("- " + employee));

        // Sort employees by salary
        Collections.sort(employees, Comparator.comparingDouble(emp -> emp.salary));
        System.out.println("\nEmployees Sorted by Salary:");
        employees.forEach(employee -> System.out.println("- " + employee));

        // Search for an employee by name
        String searchName = "Bob";
        for (Employee emp : employees) {
            if (emp.name.equals(searchName)) {
                System.out.println("\nFound: " + emp);
                break;
            }
        }
    }
}
