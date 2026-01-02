package Level2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Employee> employees = new ArrayList<>();
    static HashSet<String> employeeIds = new HashSet<>();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n1.Add  2.View  3.Update  4.Delete  5.Exit");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewEmployees();
                case 3 -> updateEmployee();
                case 4 -> deleteEmployee();
                case 5 -> System.exit(0);
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void addEmployee() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        if (employeeIds.contains(id)) {
            System.out.println("Employee ID already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        Employee emp = new Employee(id, name, salary);
        employees.add(emp);
        employeeIds.add(id);

        System.out.println("Employee added successfully!");
    }

    static void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        for (Employee e : employees) {
            System.out.println(
                    "ID: " + e.getId() +
                            " | Name: " + e.getName() +
                            " | Salary: " + e.getSalary()
            );
        }
    }

    static void updateEmployee() {
        System.out.print("Enter ID to update: ");
        String id = sc.nextLine();

        for (Employee e : employees) {
            if (e.getId().equals(id)) {
                System.out.print("New Name: ");
                e.setName(sc.nextLine());

                System.out.print("New Salary: ");
                e.setSalary(sc.nextDouble());
                sc.nextLine();

                System.out.println("Employee updated!");
                return;
            }
        }
        System.out.println("Employee not found!");
    }

    static void deleteEmployee() {
        System.out.print("Enter ID to delete: ");
        String id = sc.nextLine();

        boolean removed = employees.removeIf(e -> e.getId().equals(id));

        if (removed) {
            employeeIds.remove(id);
            System.out.println("Employee deleted!");
        } else {
            System.out.println("Employee not found!");
        }
    }
}
