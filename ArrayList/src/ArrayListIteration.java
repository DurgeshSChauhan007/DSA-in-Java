import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListIteration {
    public static void main(String[] arr) {

        // Create an ArrayList to store integers
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        // Method 1: Using a for loop with index
        System.out.println("Using for loop:");
        for (int i = 0; i < numbers.size(); i++) {
            System.out.print(numbers.get(i) + " ");
        }

        // Method 2: Using enhanced for loop (foreach)
        System.out.println("\nUsing enhanced for loop:");

        for (Integer num : numbers) {
            System.out.print(num + " ");
        }

        // Method 3: Using Iterator
        System.out.println("\nUsing Iterator:");
        Iterator<Integer> iterator = numbers.iterator();
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
    }
}
