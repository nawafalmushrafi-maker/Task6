package Task6;

import java.util.HashMap;
import java.util.HashSet;

public class LibraryBookTracker {
    //Create the main method inside the class
    public static void main(String[] args) {
        HashSet<Integer> uniqueBookId = new HashSet<>();
        HashMap<Integer, String> bookId = new HashMap<>();

        IO.println("Enter the number of the books: ");
        int NumOfBook = Integer.parseInt(IO.readln());

        int totalEntered = 0;
        if (NumOfBook <= 0) {
            System.out.println("Invalid number of books");
        } else {
            for (int i = 0; i < NumOfBook; i++) {
                IO.println("Enter the book Id: ");
                int IdOfBook = Integer.parseInt(IO.readln());

                System.out.println("Enter the title of the book: ");
                String titleBook = IO.readln();

                if (!uniqueBookId.add(IdOfBook)) {
                    System.out.println("Duplicate Book ID. Record not added");
                } else {
                    uniqueBookId.add(IdOfBook);

                    bookId.put(IdOfBook, titleBook);
                }
                totalEntered++;
            }
            System.out.println("Enter the Id you want to search for: ");
            int searchId = Integer.parseInt(IO.readln());
            if (bookId.containsKey(searchId)) {
                IO.println("Book Id: " + searchId);
                IO.println("Book title: " + bookId.get(searchId));
            } else {
                System.out.println("Book not found");
            }

            String classification;
            if (uniqueBookId.size() < 5) {
                classification = "Small Library";
            } else if (uniqueBookId.size() >= 5 && uniqueBookId.size() <= 10) {
                classification = "Medium Library";
            } else {
                classification = "Large Library";
            }

            IO.println("Total book records entered: " + totalEntered);
            IO.println("Total unique books: " + bookId.size());
            IO.println("All book IDs: " + uniqueBookId);
            IO.println("All book IDs with their corresponding titles: " + bookId);
            IO.println("Library classification: " + classification);
        }
    }
}
