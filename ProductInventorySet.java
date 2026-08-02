package Task6;


import java.util.HashSet;
public class ProductInventorySet {
    public static void main(String[] args) {
        HashSet<String> names = new HashSet<>();
        IO.println("Please enter number of products: ");
        int NumOfProducts = Integer.parseInt(IO.readln());

        int totalEntered = 0;
        if (NumOfProducts <= 0) {
            IO.println("Invalid number of students");
        } else {
        }
        for (int i = 0; i < NumOfProducts; i++) {
            IO.println("Enter name of the product: ");
            String productName = IO.readln();
            totalEntered++;

            if (!names.add(productName)) {
                IO.println("Product already exists. Duplicate entries are not allowed");
            }
        }

        System.out.println("Enter product name to search for: ");
        String searchName = IO.readln();

        String searchResult;
        if (names.contains(searchName)) {
            searchResult = "Product found in inventory";
        } else {
            searchResult = "Product not found in inventory";
        }

        String inventoryClassification;
        if (names.size() < 5) {
            inventoryClassification = "Small Inventory";
        } else if (names.size() >= 5 && names.size() <= 10) {
            inventoryClassification = "Medium Inventory";
        } else {
            inventoryClassification = "Large Inventory";
        }

        IO.println("Total products entered: " + totalEntered);
        IO.println("Total unique products: " + names.size());
        IO.println("All products in the inventory: " + names);
        IO.println("Search result: " + searchResult + " and name " + searchName);
        IO.println("The inventory classification: " + inventoryClassification);
    }
}