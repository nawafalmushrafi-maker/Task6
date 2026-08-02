package Task6;

import java.util.HashMap;

public class StudentGradesMap {
    public static void main(String[] args){

        HashMap<Integer, Double> studentId = new HashMap<>();
        System.out.println("Enter number of students: ");
        int NumOfStudent = Integer.parseInt(IO.readln());

        int totalEntered = 0;
        if(NumOfStudent<=0){
            IO.println("Invalid number of students");
        }else{

            for(int i = 0; i<NumOfStudent; i++) {
                IO.println("Enter student Id: ");
                int studId = Integer.parseInt(IO.readln());

                IO.println("Enter student grade: ");
                double grade = Double.parseDouble(IO.readln());
                totalEntered++;

                if (studentId.containsKey(studId)) {
                    System.out.println("Student ID already exists. Record not added");
                } else {
                    studentId.put(studId, grade);
                }

            }

            IO.println("Enter student ID to update: ");
            int updateId = Integer.parseInt(IO.readln());

            String result;
            if (studentId.containsKey(updateId)) {
                IO.println("Enter new grade: ");
                double newGrade = Double.parseDouble(IO.readln());
                studentId.replace(updateId, newGrade);
                result = "Grade updated successfully.";
            } else {
                result = "Student ID not found.";
            }
            System.out.println(result);

            double average = 0;
            double sum = 0;
            String classification ;
            for(double g: studentId.values()){
                sum+= g;
            }
            average = sum / studentId.size();

            if(average < 60){
                classification = "Needs Improvement";
            } else if (average>=60 && average<84) {
                classification = "Good Performance";
            }else {
                classification = "Excellent Performance";
            }

            System.out.println("Total student records: "+totalEntered);
            System.out.println("All student IDs and grades: "+studentId);
            System.out.println("Average grade: "+average);
            System.out.println("Class performance classification: "+classification);
        }
    }
}

