package Task6;

import java.util.Scanner;
import java.util.TreeSet;
public class CityDirectorySet {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TreeSet<String> cities = new TreeSet<>();
        System.out.print("Enter number of cities: ");
        int totalEntered = input.nextInt();
        input.nextLine();
        if (totalEntered <= 0) {
            System.out.println("Invalid number of cities.");
            input.close();
            return;
        }
        for (int i = 1; i <= totalEntered; i++) {
            System.out.print("Enter city name " + i + ": ");
            String cityName = input.nextLine();
            boolean added = cities.add(cityName);
            if (!added) {
                System.out.println("City already exists. Duplicate entries are not allowed.");
            }
        }
        System.out.print("Enter city name to search: ");
        String searchCity = input.nextLine();
        String searchResult;
        if (cities.contains(searchCity)) {
            searchResult = "City found in the directory.";
        } else {
            searchResult = "City not found in the directory.";
        }
        String classification;
        if (cities.size() < 5) {
            classification = "Small Directory";
        } else if (cities.size() <= 10) {
            classification = "Medium Directory";
        } else {
            classification = "Large Directory";
        }
        IO.println("Total cities entered: " + totalEntered);
        IO.println("Total unique cities: " + cities.size());
        IO.println("Cities in alphabetical order: " + cities);
        IO.println(searchResult);
        IO.println("Directory classification: " + classification);
        input.close();
    }
}