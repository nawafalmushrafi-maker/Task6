package Task6;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentAttendanceManager {
    public static void main(String[] args){
        HashMap<Integer, Integer> studentAttendance = new HashMap<>();

        Scanner input = new Scanner(System.in);
        IO.println("Please enter number of student records you want: ");
        int NumOfStudents = input.nextInt();

        if(NumOfStudents<=0){
            IO.println("Invalid number of students");
        }else{
            for(int i=0; i<NumOfStudents; i++){
                IO.println("Please enter student Id: ");
                int studentId = input.nextInt();

                IO.println("Please enter the number of student attendance: ");
                int studAttendance = input.nextInt();

                if(studentAttendance.containsKey(studentId)){
                    IO.println("Student ID already exists. Record not added");
                }else{
                    studentAttendance.put(studentId, studAttendance);
                }
            }

            int choice;
            do {
                IO.println("1. Add Student Record");
                IO.println("2. Search Student Attendance");
                IO.println("3. Update Attendance");
                IO.println("4. Remove Student Record");
                IO.println("5. Display All Attendance Records");
                IO.println("6. Display Attendance Statistics");
                IO.println("7. Exit");

                IO.println("Please choose one of choice: ");
                choice = input.nextInt();

                switch (choice){
                    case 1:
                        IO.println("Enter student Id you want to search for: ");
                        int addStudentId = input.nextInt();


                        if(studentAttendance.containsKey(addStudentId)){
                            IO.println("Student record is exists");
                        }else{
                            IO.println("Please enter the new record of the student: ");
                            int addStudentRecord = input.nextInt();
                            studentAttendance.put(addStudentId, addStudentRecord);
                            IO.println("Student added successfully!");
                        }
                        break;
                    case 2:
                        IO.println("Enter student Id you want to search for: ");
                        int searchId = input.nextInt();
                        if(studentAttendance.containsKey(searchId)){
                            IO.println("Student record found: "+studentAttendance.get(searchId));
                        }else{
                            IO.println("Student not found..");
                        }
                        break;
                    case 3:
                        IO.println("Please enter student Id you want to search for");
                        int searchStudent = input.nextInt();
                        if(studentAttendance.containsKey(searchStudent)){
                            IO.println("Please enter the new student attendance record: ");
                            int newRecord = input.nextInt();
                            studentAttendance.replace(searchStudent, newRecord);
                            IO.println("Student attendance record updated successfully..");
                        }else{
                            IO.println("Student not found..");
                        }
                        break;
                    case 4:
                        IO.println("Please enter student Id you want to remove: ");
                        int removeId = input.nextInt();
                        if(studentAttendance.containsKey(removeId)){
                            studentAttendance.remove(removeId);
                            IO.println("Student removed successfully..");
                        }else{
                            IO.println("Student not found..");
                        }
                        break;
                    case 5:
                        for(Map.Entry<Integer, Integer>entry:studentAttendance.entrySet()){
                            IO.println("Student Id: "+entry.getKey()+" | and student attendance record: "+entry.getValue());
                        }
                        break;
                    case 6:
                        int totalStudents = studentAttendance.size();
                        if(totalStudents ==0){
                            IO.println("No student registered!");
                            break;
                        }

                        int totalRecords = 0;
                        int highestRecord = -1;
                        int lowestRecord = Integer.MAX_VALUE;
                        int maxStudentAttendance = -1;
                        int minStudentAttendance = -1;
                        for(Map.Entry<Integer, Integer>entry:studentAttendance.entrySet()){
                            int studentIdKey = entry.getKey();
                            int studentRecords = entry.getValue();

                            totalRecords+= studentRecords;

                            if(studentRecords > highestRecord){
                                highestRecord = studentRecords;
                                maxStudentAttendance = studentIdKey;
                            }

                            if(studentRecords < lowestRecord){
                                lowestRecord = studentRecords;
                                minStudentAttendance = studentIdKey;
                            }
                        }
                        double average = (double) totalRecords / totalStudents;
                        IO.println("Total number of students: "+totalStudents);
                        IO.println("Total attendance days: "+totalRecords);
                        IO.println("Average attendance"+average);
                        IO.println("Student with the highest attendance: "+maxStudentAttendance);
                        IO.println("Student with the lowest attendance: "+minStudentAttendance);
                        break;
                    case 7:
                        IO.println("Exit");
                        break;
                    default:
                        IO.println("Invalid number entered");
                }
            }while (choice!=7);
        }
        input.close();
    }
}