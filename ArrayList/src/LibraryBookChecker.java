import java.util.ArrayList;

public class LibraryBookChecker {
    public static void main(String[] arr) {
        // Create an ArrayList for library books
        ArrayList<String> libraryBooks = new ArrayList<>();

        libraryBooks.add("Mystery Novel");
        libraryBooks.add("Sci-Fi Adventure");
        libraryBooks.add("Romance Book");
        libraryBooks.add("Historical Fiction");


        // Create an ArrayList for requested books
        ArrayList<String> requestedBooks = new ArrayList<>();
        requestedBooks.add("Mystery Novel");
        requestedBooks.add("Sci-Fi Adventure");

        // Check if all requested books are in the library
        boolean allAvailable = libraryBooks.containsAll(requestedBooks);
        System.out.println("All requested book available? " + allAvailable);

        // Create an ArrayList for genre filter
        ArrayList<String> fictionGenres = new ArrayList<>();
        fictionGenres.add("Sci-Fi Adventure");
        fictionGenres.add("Historical Fiction");

        // Retains only fiction genres in the library
        libraryBooks.retainAll(fictionGenres);
        System.out.println("Library after retaining only fiction genres: "  + libraryBooks);
    }
}
