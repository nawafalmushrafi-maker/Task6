package Task6;

import java.util.HashMap;
import java.util.Scanner;
public class EmployeeDirectoryMap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HashMap<Integer, String> employees = new HashMap<>();
        System.out.print("Enter number of employees: ");
        int totalEntered = input.nextInt();
        input.nextLine();
        if (totalEntered <= 0) {
            System.out.println("Invalid number of employees.");
            input.close();
            return;
        }
        for (int i = 1; i <= totalEntered; i++) {
            System.out.print("Enter employee ID: ");
            int employeeId = input.nextInt();
            input.nextLine();
            System.out.print("Enter employee name: ");
            String employeeName = input.nextLine();
            if (employees.containsKey(employeeId)) {
                System.out.println("Employee ID already exists. Please enter a unique ID.");
            } else {
                employees.put(employeeId, employeeName);
            }
        }
        System.out.print("Enter employee ID to search: ");
        int searchId = input.nextInt();
        String searchResult;
        if (employees.containsKey(searchId)) {
            searchResult = "Employee Found: " + employees.get(searchId);
        } else {
            searchResult = "Employee ID not found.";
        }
        String classification;
        if (employees.size() < 5) {
            classification = "Small Company";
        } else if (employees.size() <= 10) {
            classification = "Medium Company";
        } else {
            classification = "Large Company";
        }
        IO.println("Total employee records entered: " + totalEntered);
        IO.println("Total unique employees: " + employees.size());
        IO.println("All employees: " + employees);
        IO.println(searchResult);
        IO.println("Company classification: " + classification);
        input.close();
    }
}
