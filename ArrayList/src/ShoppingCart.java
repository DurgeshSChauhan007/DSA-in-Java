import java.util.ArrayList;

public class ShoppingCart {
    // Class to represent a product
    static class Product {
        String name;
        double price;

        Product(String name, double price) {
            this.name = name;
            this.price = price;
        }

        @Override
        public String toString() {
            return name + " ($" + price + ")";
        }
    }

    public static void main(String[] arr) {
        // Create an ArrayList for products
        ArrayList<Product> cart = new ArrayList<>();
        cart.add(new Product("Laptop", 999.99));
        cart.add(new Product("Mouse", 29.99));
        cart.add(new Product("Keyboard", 59.99));

        // Display cart using forEach
        System.out.println("Shopping Cart Items:");
        cart.forEach(product -> System.out.println("- " + product));

        // Calculate total price using forEach
        double[] total = {0.0};     // Array to modify in lambda
        cart.forEach(product -> total[0] += product.price);
        System.out.printf("Total Price: $%.2f\n", total[0]);

    }
}
