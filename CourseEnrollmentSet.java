package Task6;

import java.util.HashSet;
import java.util.Scanner;
public class CourseEnrollmentSet {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HashSet<String> courses = new HashSet<>();
        System.out.print("Enter number of courses: ");
        int totalEntered = input.nextInt();
        input.nextLine();
        if (totalEntered <= 0) {
            System.out.println("Invalid number of courses.");
            input.close();
            return;
        }
        for (int i = 1; i <= totalEntered; i++) {
            System.out.print("Enter course name " + i + ": ");
            String courseName = input.nextLine();
            boolean added = courses.add(courseName);
            if (!added) {
                System.out.println("Course already exists. Duplicate entries are not allowed.");
            }
        }
        System.out.print("Enter course name to remove: ");
        String removeCourse = input.nextLine();
        String removalResult;
        if (courses.remove(removeCourse)) {
            removalResult = "Course removed successfully.";
        } else {
            removalResult = "Course not found.";
        }
        String classification;
        if (courses.size() < 4) {
            classification = "Small Course Catalog";
        } else if (courses.size() <= 8) {
            classification = "Medium Course Catalog";
        } else {
            classification = "Large Course Catalog";
        }
        IO.println("Total courses entered: " + totalEntered);
        IO.println("Total unique courses remaining: " + courses.size());
        IO.println("All remaining courses: " + courses);
        IO.println(removalResult);
        IO.println("Course catalog classification: " + classification);
        input.close();
    }
}

