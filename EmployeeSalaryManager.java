package Task6;

import java.util.HashMap;
import java.util.Scanner;
public class EmployeeSalaryManager {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HashMap<Integer, Double> employeeSalaries = new HashMap<>();
        System.out.print("Enter number of employees: ");
        int numberOfEmployees = input.nextInt();
        if (numberOfEmployees <= 0) {
            System.out.println("Invalid number of employees.");
            input.close();
            return;
        }
        for (int i = 1; i <= numberOfEmployees; i++) {
            System.out.print("Enter employee ID: ");
            int employeeId = input.nextInt();
            System.out.print("Enter salary: ");
            double salary = input.nextDouble();
            if (employeeSalaries.containsKey(employeeId)) {
                System.out.println("Employee ID already exists. Record not added.");
            } else {
                employeeSalaries.put(employeeId, salary);
            }
        }
        int choice;
        do {
            System.out.println("1. Add Employee");
            System.out.println("2. Search Employee");
            System.out.println("3. Update Salary");
            System.out.println("4. Remove Employee");
            System.out.println("5. Display All Employees");
            System.out.println("6. Display Salary Statistics");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter employee ID: ");
                    int newId = input.nextInt();
                    System.out.print("Enter salary: ");
                    double newSalary = input.nextDouble();
                    if (employeeSalaries.containsKey(newId)) {
                        System.out.println("Employee ID already exists.");
                    } else {
                        employeeSalaries.put(newId, newSalary);
                        System.out.println("Employee added successfully.");
                    }
                    break;
                case 2:
                    System.out.print("Enter employee ID: ");
                    int searchId = input.nextInt();
                    if (employeeSalaries.containsKey(searchId)) {
                        System.out.println("Salary: " + employeeSalaries.get(searchId));
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;
                case 3:
                    System.out.print("Enter employee ID: ");
                    int updateId = input.nextInt();
                    if (employeeSalaries.containsKey(updateId)) {
                        System.out.print("Enter new salary: ");
                        double updatedSalary = input.nextDouble();
                        employeeSalaries.replace(updateId, updatedSalary);
                        System.out.println("Salary updated successfully.");
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter employee ID: ");
                    int removeId = input.nextInt();
                    if (employeeSalaries.remove(removeId) != null) {
                        System.out.println("Employee removed successfully.");
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;
                case 5:
                    for (int id : employeeSalaries.keySet()) {
                        System.out.println("Employee ID: " + id + " Salary: " + employeeSalaries.get(id));
                    }
                    break;
                case 6:
                    if (employeeSalaries.isEmpty()) {
                        System.out.println("No employee records.");
                        break;
                    }
                    double highestSalary = Double.MIN_VALUE;
                    double lowestSalary = Double.MAX_VALUE;
                    double totalPayroll = 0;
                    for (double salary : employeeSalaries.values()) {
                        totalPayroll += salary;
                        if (salary > highestSalary) {
                            highestSalary = salary;
                        }
                        if (salary < lowestSalary) {
                            lowestSalary = salary;
                        }
                    }
                    double averageSalary = totalPayroll / employeeSalaries.size();
                    IO.println("Highest salary: " + highestSalary);
                    IO.println("Lowest salary: " + lowestSalary);
                    IO.println("Average salary: " + averageSalary);
                    IO.println("Total payroll: " + totalPayroll);
                    break;
                case 7:
                    IO.println("Program ended.");
                    break;
                default:
                    IO.println("Invalid choice.");
            }
        } while (choice != 7);
        input.close();
    }
}
