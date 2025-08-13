import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class GradeManager {
    public static void main(String[] arr) {
        // Create an ArrayList for grades
        ArrayList<Integer> grades = new ArrayList<>();
        grades.add(85);
        grades.add(90);
        grades.add(75);
        grades.add(95);
        grades.add(70);

        // Display initial grades
        System.out.println("Initial Grades: " + grades);

        // Remove failing grades (<80) using removeIf
        grades.removeIf(grade -> grade < 80);
        System.out.println("After removing failing grades (<80): " + grades);

        // Sort grades in ascending order
        Collections.sort(grades);
        System.out.println("Sorted Grades (ascending): " + grades);

        // Sort in descending order (using Comparator)
        Collections.sort(grades, Collections.reverseOrder());
        System.out.println("Sorted Grades (descending): " + grades);


    }
}
