import java.util.*;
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
public class StudentStatistics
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

        //Paassed Students Count
        long passedCount = students.stream()
                .filter(s -> s.marks >= 50)
                .count();

        //Highest Mark
        double highestMark = students.stream()
                .mapToDouble(s -> s.marks)
                .max()
                .orElse(0);

        //Average mark
        double averageMark = students.stream()
                .mapToDouble(s -> s.marks)
                .average()
                .orElse(0);

        System.out.println("Number of Passed Students: " + passedCount);
        System.out.println("Highest Mark: " + highestMark);
        System.out.println("Average Mark: " + averageMark);
    }
}

