import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class Student1 {
    String name;
    int age;

    Student1(String name, int age) {
        this.name = name;
        this.age = age;
    }
}


public class SortByAge {
    public static void main(String args[]) {
        List<Student1> students = Arrays.asList (
                new Student1("Ramesh", 24),
                new Student1("Mohan", 25),
                new Student1("Aakash", 21)
            );

        Collections.sort(students, (s1, s2) -> s1.age - s2.age);

        System.out.println("Sorted by age: ");

        for(Student1 s : students) {
            System.out.println(s.name + ": " + s.age);
        }
    }
}
