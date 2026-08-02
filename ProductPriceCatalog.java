package Task6;

import java.util.HashMap;

public class ProductPriceCatalog {
    public static void main(String[] args) {
        HashMap<String, Double> products = new HashMap<>();

        System.out.println("Enter number of products: ");
        int NumOfProduct = Integer.parseInt(IO.readln());
        int totalEntered = 0;
        if (NumOfProduct <= 0) {
            IO.println("Invalid number of products");
        } else {
            for (int i = 0; i < NumOfProduct; i++) {
                IO.println("Enter product name: ");
                String productName = IO.readln();

                System.out.println("Enter product prices: ");
                double productPrice = Double.parseDouble(IO.readln());

                totalEntered++;

                if (products.containsKey(productName)) {
                    IO.println("Product already exists. Record not added");
                } else {
                    products.put(productName, productPrice);
                }
            }

            System.out.println("Enter product name to search for: ");
            String searchName = IO.readln();

            String result;
            if (products.containsKey(searchName)) {
                System.out.println("Current price: " + products.get(searchName));
                IO.println("Do you want to update the price (Y/N)? ");
                String response = IO.readln();

                if (response.equalsIgnoreCase("Y")) {
                    IO.println("Enter new price: ");
                    double newPrice = Double.parseDouble(IO.readln());
                    products.replace(searchName, newPrice);
                    result = "Price updated successfully";
                } else {
                    result = "Price was not updated";
                }
            } else {
                result = "Product not found";
            }

            String classification;
            if (products.size() < 5) {
                classification = "Small Inventory";
            } else if (products.size() >= 5 && products.size() <= 10) {
                classification = "Medium Inventory";
            } else {
                classification = "Large Inventory";
            }

            IO.println("Total products entered: " + totalEntered);
            IO.println("Total unique products: " + products.size());
            IO.println("All product names and prices: " + products);
            IO.println("Search and update result:  " + result);
            IO.println("Inventory classification: " + classification);
        }
    }
}
