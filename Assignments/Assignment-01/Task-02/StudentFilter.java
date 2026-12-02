import java.util.*;
import java.util.function.*;
class Student 
{
    int studentId;
    String name;
    double marks;
    Student(int studentId, String name, double marks) 
    {
        this.studentId = studentId;
        this.name = name;
        this.marks = marks;
    }
}
public class StudentFilter
{
    public static void main(String[] args) 
    {
        List<Student> students = new ArrayList<>();
        students.add(new Student(101, "John", 85.5));
        students.add(new Student(102, "Varna", 78.0));
        students.add(new Student(103, "Mahi", 92.5));
        students.add(new Student(104, "Dev", 88.0));
        students.add(new Student(105, "Naviya", 76.5));
        students.add(new Student(106, "Hema", 81.0));
        students.add(new Student(107, "Ishwarya", 95.0));
        students.add(new Student(108, "Bob", 89.5));
        students.add(new Student(109, "Vijay", 72.0));
        students.add(new Student(110, "Suresh", 90.0));
        Predicate<Student> passed = s -> s.marks >= 50;
        Function<Student, String> display = s -> s.studentId + " - " + s.name + " - " + s.marks;
        Consumer<String> print = s -> System.out.println(s);
        students.stream()
                .filter(passed)
                .map(display)
                .forEach(print);
    }
}

