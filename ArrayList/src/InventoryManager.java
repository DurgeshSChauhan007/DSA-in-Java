import java.util.ArrayList;
import java.util.Arrays;

public class InventoryManager {
    public static void main(String[] arr) {
        // Create an ArrayList for inventory items
        ArrayList<String> inventory = new ArrayList<>();
        inventory.add("Laptop");
        inventory.add("Mouse");
        inventory.add("Keyboard");
        inventory.add("Monitor");

        // Convert ArrayList to array
        Object[] inventoryArray = inventory.toArray();
        System.out.println("Inventory as array:" + Arrays.toString(inventoryArray));

        // Get a sublist (items from index 1 to 3, exclusive)
        ArrayList<String> subInventory = new ArrayList<>(inventory.subList(1, 3));
        System.out.println("Sublist (index 1 to 2):" + subInventory);

        // Create another ArrayList for new items
        ArrayList<String> newItems = new ArrayList<>();
        newItems.add("Headphones");
        newItems.add("Webcam");

        // Add all new items to inventory
        inventory.addAll(newItems);
        System.out.println("After adding new items:" + inventory);

    }
}
