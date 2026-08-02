package Task6;

import java.util.HashSet;

public class StudentSetManager {
    public static void main(String[] args){

        HashSet<String> studentsId = new HashSet<>();

        System.out.println("Please enter number of student Id: ");
        int NumOfId = Integer.parseInt(IO.readln());

        int totalEntered = 0;
        if(NumOfId<=0){
            System.out.println("Invalid number of students");
        }else{
            for(int i = 0; i<NumOfId; i++){
                IO.println("Enter student ID: ");
                String id = IO.readln();
                totalEntered++;

                if(!studentsId.add(id)){
                    System.out.println("Duplicate ID detected. ID was not added.");
                }
            }

            String classification;
            if(studentsId.size()<5){
                classification = "Small Registration";
            } else if (studentsId.size()>= 5 && studentsId.size()<=10) {
                classification = "Medium Registration";
            } else {
                classification = "Large Registration";
            }

            System.out.println("The total IDs entered: "+totalEntered);
            System.out.println("The total unique student IDs: "+studentsId.size());
            System.out.println("All unique student IDs: "+studentsId);
            System.out.println("Registration classification: "+classification);
        }



    }
}

