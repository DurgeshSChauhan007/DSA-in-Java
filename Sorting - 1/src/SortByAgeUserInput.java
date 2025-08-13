import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class SortByAgeUserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of Students: ");
        int n = sc.nextInt();
        sc.nextLine();

        List<Student> students = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            String name = sc.nextLine();
            System.out.print("Enter age of student " + (i + 1) + ": ");
            int age = sc.nextInt();
            sc.nextLine();
            students.add(new Student(name, age));
        }

        // Sort by student's age
        Collections.sort(students, (s1, s2) -> s1.age - s2.age);

        System.out.println("\nStudents sorted by age: ");
        for(Student s: students) {
            System.out.println(s.name + " - " + s.age);
        }

        // Time Complexity: O(n*logn + n*k)
        // Space Complexity: O(n)

        sc.close();
    }
}
