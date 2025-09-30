import java.util.*;
import java.util.stream.Collectors;

class Student {
    String name;
    double marks;

    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " (" + marks + ")";
    }
}

public class StudentStreamExample {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Alice", 80),
                new Student("Bob", 70),
                new Student("Charlie", 90),
                new Student("David", 65)
        );

        List<String> filteredSortedNames = students.stream()
                .filter(s -> s.marks > 75)                   // Filter marks > 75
                .sorted(Comparator.comparingDouble(s -> s.marks)) // Sort by marks ascending
                .map(s -> s.name)                            // Extract names
                .collect(Collectors.toList());

        System.out.println("Students scoring above 75% sorted by marks:");
        filteredSortedNames.forEach(System.out::println);
    }
}
