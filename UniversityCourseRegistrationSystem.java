package Task6;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class UniversityCourseRegistrationSystem {
    public static void main(String[] args) {
        HashSet<Integer> studentId = new HashSet<>();
        HashMap<Integer, HashSet<String>> studentCourse = new HashMap<>();

        IO.println("Please enter number of students: ");
        int NumOfStudents = Integer.parseInt(IO.readln());

        if (NumOfStudents <= 0) {
            IO.println("Invalid number of students");
        } else {
            for (int i = 0; i < NumOfStudents; i++) {

                IO.println("Please enter student id: ");
                int studId = Integer.parseInt(IO.readln());

                if (studentId.contains(studId)) {
                    IO.println("Student ID already exists");
                } else {
                    studentId.add(studId);

                    IO.println("Please enter number of courses: ");
                    int numOfCourses = Integer.parseInt(IO.readln());

                    HashSet<String> courseSet = new HashSet<>();
                    for (int j = 0; j < numOfCourses; j++) {
                        IO.println("Enter course name: ");
                        String course = IO.readln();
                        if (!courseSet.add(course)) {
                            IO.println("Duplicated course name!");
                        }
                    }
                    studentCourse.put(studId, courseSet);
                }
            }
            int choice = 0;
            while (choice != 6) {
                IO.println("1. Search Student");
                IO.println("2. Add Course to Student");
                IO.println("3. Remove Course from Student");
                IO.println("4. Display All Students");
                IO.println("5. Display Registration Statistics");
                IO.println("6. Exit");

                IO.println("Please choose on of the choices:");
                choice = Integer.parseInt(IO.readln());

                switch (choice) {
                    case 1:
                        IO.println("Enter student Id you want to search for: ");
                        int searchId = Integer.parseInt(IO.readln());
                        if (studentId.contains(searchId)) {
                            IO.println(studentCourse.get(searchId));
                        } else {
                            IO.println("Student not found");
                        }
                        break;
                    case 2:
                        IO.println("Enter student Id to add course: ");
                        int searchId1 = Integer.parseInt(IO.readln());

                        if (studentCourse.containsKey(searchId1)) {
                            IO.println("Please enter new course you want to add");
                            String newCourse = IO.readln();
                            HashSet<String> courses = studentCourse.get(searchId1);
                            if (courses.contains(newCourse)) {
                                IO.println("course exists!");
                            } else {
                                courses.add(newCourse);
                                IO.println("Course added successfully");
                            }
                        } else {
                            IO.println("Id not found");
                        }
                        break;
                    case 3:
                        IO.println("Enter student Id to remove course: ");
                        int searchId2 = Integer.parseInt(IO.readln());

                        if (studentCourse.containsKey(searchId2)) {
                            IO.println("Enter student course name: ");
                            String removeCourse = IO.readln();
                            HashSet<String> courses = studentCourse.get(searchId2);
                            if (courses.remove(removeCourse)) {
                                IO.println("Course removed successfully");
                            } else {
                                IO.println("Course not found!");
                            }
                        } else {
                            IO.println("Student not found");
                        }
                        break;
                    case 4:
                        for (Map.Entry<Integer, HashSet<String>> entry : studentCourse.entrySet()) {
                            IO.println("Student ID: " + entry.getKey() + " | Courses: " + entry.getValue());
                        }
                        break;
                    case 5:
                        int totalStudents = studentId.size();
                        if (totalStudents == 0) {
                            IO.println("No students registered!");
                            break;
                        }
                        int totalCourses = 0;
                        int highestCourse = -1;
                        int lowestCourse = Integer.MAX_VALUE;
                        int maxStudentId = -1;
                        int minStudentId = -1;
                        for (Map.Entry<Integer, HashSet<String>> entry : studentCourse.entrySet()) {
                            int studentIdKey = entry.getKey();
                            int courseCount = entry.getValue().size();
                            totalCourses += courseCount;
                            if (courseCount > highestCourse) {
                                highestCourse = courseCount;
                                maxStudentId = studentIdKey;
                            }
                            if (courseCount < lowestCourse) {
                                lowestCourse = courseCount;
                                minStudentId = studentIdKey;
                            }
                        }
                        double average = (double) totalCourses / totalStudents;
                        System.out.println("Total number of students" + totalStudents);
                        System.out.println("Total number of course registrations" + totalCourses);
                        System.out.println("Student " + maxStudentId + " with the highest number of registered courses " + highestCourse);
                        System.out.println("Student " + minStudentId + " with the lowest number of registered courses " + lowestCourse);
                        System.out.println("Average number of courses per student: " + average);
                        break;
                    case 6:
                        System.out.println("Exit");
                        break;
                    default:
                        System.out.println("Invalid number entered");
                }
            }

        }
    }
}


