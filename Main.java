import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    double marks;

    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Aman", 80),
                new Student("Bhavna", 65),
                new Student("Chirag", 90),
                new Student("Deepa", 70),
                new Student("Esha", 85)
        );

        System.out.println("Students scoring above 75% (sorted by marks):");

        students.stream()
                .filter(s -> s.marks > 75) // filter condition
                .sorted((s1, s2) -> Double.compare(s1.marks, s2.marks)) // sort by marks ascending
                .map(s -> s.name + " (" + s.marks + ")") // extract only names with marks
                .forEach(System.out::println);
    }
}
