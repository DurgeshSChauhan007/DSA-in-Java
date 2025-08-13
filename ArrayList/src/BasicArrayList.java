import java.util.ArrayList;

public class BasicArrayList {
    public static void main(String[] arr) {
        // Create an arraylist to store strings
        ArrayList<String> names = new ArrayList<>();

        // Add elements
        names.add("Anirudh");
        names.add("Bhuvan");
        names.add("Chirag");
        names.add("Deepanshu");

        // Display the ArrayList
        System.out.println("Original ArrayList:" + names);

        // Add an element at a specific index
        names.add(1, "Aman");

        // Display after adding
        System.out.println("After adding Aman at index 1:" + names);

        // Remove an element
        names.remove("Bhuvan");

        // Display after removal
        System.out.println("After removing Bob: " + names);

        // Get size
        System.out.println("Size of ArrayList: " + names.size());

        // Check if an element exist
        System.out.println("Conatins Charlie? " + names.contains("Charlie"));

        System.out.println("Contains Chirag? " + names.contains("Chirag"));

    }
}
