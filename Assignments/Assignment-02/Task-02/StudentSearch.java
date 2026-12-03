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
    void display() 
    {
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}
public class StudentSearch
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
        
        int searchId = 150;
        Optional<Student> result = students.stream()
                .filter(s -> s.studentId == searchId)
                .findFirst();

        if(result.isPresent()) 
        {
            System.out.println("Student Found:");
            result.get().display();
        } 
        else 
        {
            System.out.println("Student not found!");
        }
    }
}

