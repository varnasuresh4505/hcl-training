import java.util.*;
import java.util.stream.*;
import java.util.concurrent.*;
import java.util.function.Predicate;
public class StudentManagement 
{
    public static void main(String[] args) 
    {

        List<Student> students = List.of(
            new Student(101, "Arun", "CSE", 6, 80, 85, 90),
            new Student(102, "Priya", "IT", 6, 90, 85, 80),
            new Student(103, "Kumar", "AIML", 6, 60, 65, 70),
            new Student(104, "Divya", "CSE", 6, 95, 90, 98),
            new Student(105, "Rahul", "IT", 6, 70, 75, 72),
            new Student(106, "Sneha", "AIML", 6, 88, 90, 92),
            new Student(107, "Vijay", "CSE", 6, 65, 60, 70),
            new Student(108, "Anu", "IT", 6, 85, 82, 80),
            new Student(109, "Ravi", "AIML", 6, 75, 78, 80),
            new Student(110, "Meena", "CSE", 6, 90, 95, 93)
        );

        // Print all students
        System.out.println("\nALL STUDENTS\n");
        students.forEach(Student::display);

        // Students score above 75% using Predicate and Streams
        System.out.println("\nSTUDENTS ABOVE 75%\n");
        Predicate<Student> p = s -> s.getPercentage() > 75;
        students.stream()
                .filter(p)
                .forEach(s -> System.out.printf("%s - %.2f%%%n", s.name, s.getPercentage()));

        // Average marks calculation using mapToDouble() and average()
        System.out.println("\nAVERAGE MARKS\n");
        double avg = students.stream()
                .mapToDouble(s -> s.mark1 + s.mark2 + s.mark3)
                .average()
                .orElse(0);
        System.out.printf("Average Total Marks: %.2f%n", avg);

        // Highest total mark students
        System.out.println("\nTOPPER\n");
        Optional<Student> topper = students.stream()
                .max(Comparator.comparingDouble(Student::getTotal));
        topper.ifPresent(s -> System.out.println(s.name + " - " + s.getTotal()));

        // Group students based on department

        System.out.println("\nDEPARTMENT GROUPING\n");
        Map<String, List<Student>> groups = students.stream()
                .collect(Collectors.groupingBy(s -> s.department));
        groups.forEach((dept, list) -> {
            System.out.println(dept + " : " + list.size() + " students");
        });

        // Sort students based on total marks using Comparator
        System.out.println("\nSORTED STUDENTS\n");
        students.stream()
                .sorted(Comparator.comparingDouble(Student::getTotal).reversed())
                .forEach(s -> System.out.println(s.name + " - " + s.getTotal()));

        // Search student using Optional
        System.out.println("\nSEARCH STUDENT\n");
        Optional<Student> result = students.stream()
                .filter(s -> s.id == 110)
                .findFirst();
        System.out.println(
                result.map(s -> s.name).orElse("Student not found"));

        // Department-wise performance report
        System.out.println("\nDEPARTMENT PERFORMANCE REPORT\n");
        groups.forEach((dept, list) -> {
            double departmentAverage = list.stream()
                    .mapToDouble(Student::getPercentage)
                    .average()
                    .orElse(0);
            System.out.println("Department: " + dept);
            System.out.println("Number of Students: " + list.size());
            System.out.printf("Average Percentage: %.2f%%%n", departmentAverage);
        });

        // Top three students list
        System.out.println("\nTOP THREE STUDENTS\n");
        students.stream()
                .sorted(Comparator.comparingDouble(Student::getTotal).reversed())
                .limit(3)
                .forEach(s -> System.out.println(s.name + " - " + s.getTotal()));

        // Asynchronous performance report using CompletableFuture
        System.out.println("\nPERFORMANCE REPORT\n");
        CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
            students.stream()
                    .filter(s -> s.getPercentage() > 75)
                    .forEach(s -> System.out.printf("%s - %.2f%%%n", s.name, s.getPercentage()));
        });
        future.join();
    }
        private static class Student 
        {
                private final int id;
                private final String name;
                private final String department;
                private final int semester;
                private final double mark1;
                private final double mark2;
                private final double mark3;
                Student(int id, String name, String department, int semester, double mark1, double mark2, double mark3) 
                {
                        this.id = id;
                        this.name = name;
                        this.department = department;
                        this.semester = semester;
                        this.mark1 = mark1;
                        this.mark2 = mark2;
                        this.mark3 = mark3;
                }
                double getTotal() 
                {
                        return mark1 + mark2 + mark3;
                }
                double getPercentage() 
                {
                        return getTotal() / 3.0;
                }
                void display() 
                {
                        System.out.printf("ID: %d, Name: %s, Department: %s, Semester: %d, Marks: %.0f, %.0f, %.0f, Total: %.0f, Percentage: %.2f%%%n",
                                        id, name, department, semester, mark1, mark2, mark3,
                                        getTotal(), getPercentage());
                }
        }
}
