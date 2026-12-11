import java.util.*;
import java.util.stream.Collectors;
public class JavaStreamTasks 
{
    public static void main(String[] args) 
    {
        List<Student> students = Arrays.asList(
                new Student("Arun", 85),
                new Student("Bala", 70),
                new Student("Arun", 90),
                new Student("Divya", 60),
                new Student("Kavi", 75)
        );

        // TASK 1:Find students who scored above 75

        List<Student> above75 = students.stream()
                .filter(s -> s.getMarks() > 75)
                .collect(Collectors.toList());
        System.out.println("Task 1 - Students above 75:");
        above75.forEach(System.out::println);

        // TASK 2:Calculate average marks

        double average = students.stream()
                .mapToInt(Student::getMarks)
                .average()
                .orElse(0.0);
        System.out.println("\nTask 2 - Average marks: " + average);

        // TASK 3:Convert student names and marks into a Map
        // AI error
        
        // Map<String, Integer> studentMarks = students.stream()
        //         .collect(Collectors.toMap(
        //                 Student::getName,
        //                 Student::getMarks
        //         ));
        // System.out.println("\nTask 3 - Student marks: " + studentMarks);
        
        // Corrected TASK 3:Convert student names and marks into a Map with List of marks for duplicate names
        Map<String, List<Integer>> studentMarks = students.stream()
        .collect(Collectors.groupingBy(
                Student::getName,
                Collectors.mapping(
                        Student::getMarks,
                        Collectors.toList()
                )
        ));
        System.out.println("\nTask 3 - Student marks: " + studentMarks);
    }
    static class Student 
    {
        private String name;
        private int marks;
        public Student(String name, int marks) 
        {
            this.name = name;
            this.marks = marks;
        }
        public String getName() 
        {
            return name;
        }
        public int getMarks() 
        {
            return marks;
        }
        @Override
        public String toString() 
        {
            return name + " - " + marks;
        }
    }
}
