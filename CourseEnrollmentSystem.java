package Task6;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class CourseEnrollmentSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HashSet<Integer> studentIds = new HashSet<>();
        HashMap<Integer, String> enrollments = new HashMap<>();
        System.out.print("Enter number of students: ");
        int totalEntered = input.nextInt();
        input.nextLine();
        if (totalEntered <= 0) {
            System.out.println("Invalid number of students.");
            input.close();
            return;
        }
        for (int i = 1; i <= totalEntered; i++) {
            System.out.print("Enter student ID: ");
            int studentId = input.nextInt();
            input.nextLine();
            System.out.print("Enter course name: ");
            String courseName = input.nextLine();
            if (studentIds.contains(studentId)) {
                System.out.println("Student ID already exists. Record not added.");
            } else {
                studentIds.add(studentId);
                enrollments.put(studentId, courseName);
            }
        }
        System.out.print("Enter student ID to update: ");
        int updateId = input.nextInt();
        input.nextLine();
        if (studentIds.contains(updateId)) {
            System.out.print("Enter new course name: ");
            String newCourse = input.nextLine();
            enrollments.replace(updateId, newCourse);
            System.out.println("Course updated successfully.");
        } else {
            System.out.println("Student ID not found.");
        }
        String classification;
        if (studentIds.size() < 5) {
            classification = "Small Enrollment";
        } else if (studentIds.size() <= 15) {
            classification = "Medium Enrollment";
        } else {
            classification = "Large Enrollment";
        }
        System.out.println("Total student records entered: " + totalEntered);
        System.out.println("Total unique students: " + studentIds.size());
        System.out.println("All student IDs: " + studentIds);
        System.out.println("All enrollments: " + enrollments);
        System.out.println("Enrollment classification: " + classification);
        input.close();
    }
}

