import java.util.List;
import java.util.Map;
import java.util.Set;
public class ModernJavaLab 
{
    sealed interface Shape permits Circle, Rectangle, Triangle 
    {

    }
    record Circle(double radius) implements Shape 
    {
        Circle 
        {
            if(radius <= 0) 
            {
                throw new IllegalArgumentException("Radius must be positive");
            }
        }
    }
    record Rectangle(double length, double width) implements Shape 
    {
        Rectangle 
        {
            if(length <= 0 || width <= 0) 
            {
                throw new IllegalArgumentException("Dimensions must be positive");
            }
        }
    }
    record Triangle(double base, double height) implements Shape 
    {
        Triangle 
        {
            if(base <= 0 || height <= 0) 
            {
                throw new IllegalArgumentException("Dimensions must be positive");
            }
        }
    }
    static double calculateArea(Shape shape) 
    {
        return switch (shape) 
        {
            case Circle c -> Math.PI * c.radius() * c.radius();
            case Rectangle r -> r.length() * r.width();
            case Triangle t -> 0.5 * t.base() * t.height();
        };
    }
    static String getInvoiceStatus(String status) 
    {
        return switch(status) 
        {
            case "PAID" -> "Payment completed";
            case "PENDING" -> "Payment is pending";
            case "CANCELLED" -> "Invoice cancelled";
            default -> "Unknown status";
        };
    }
    public static void main(String[] args) 
    {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(10, 5);
        Shape triangle = new Triangle(8, 6);
        System.out.println("Circle area: " + calculateArea(circle));
        System.out.println("Rectangle area: " + calculateArea(rectangle));
        System.out.println("Triangle area: " + calculateArea(triangle));
        if(circle instanceof Circle c) 
        {
            System.out.println("Circle radius: " + c.radius());
        }
        String invoiceEmail = """
                Dear Customer,
                Your invoice has been generated successfully.
                Invoice Number: INV-101
                Amount: Rs. 2500
                Status: PAID

                Thank you!
                """;
        System.out.println("\nInvoice Email:");
        System.out.println(invoiceEmail);
        List<String> subjects = List.of("Java", "Python", "SQL");
        Set<Integer> marks = Set.of(80, 90, 75);
        Map<Integer, String> students = Map.of(
                101, "Arun",
                102, "Priya"
        );
        System.out.println("Subjects: " + subjects);
        System.out.println("Marks: " + marks);
        System.out.println("Students: " + students);
        try 
        {
            subjects.add("Spring Boot");
        } 
        catch(UnsupportedOperationException e) 
        {
            System.out.println("Cannot modify List.of(): " + e);
        }
        String userInput = "   Varna   ";
        String cleanedInput = userInput.strip();
        if(cleanedInput.isBlank()) 
        {
            System.out.println("Name cannot be empty");
        } 
        else 
        {
            System.out.println("Cleaned name: " + cleanedInput);
        }
        var message = "Welcome to Java 21";
        System.out.println(message);
        String text = "Java\nSpring Boot\nReact";
        System.out.println("\nLines in text:");
        text.lines().forEach(System.out::println);
        System.out.println("Repeated text: " + "Java ".repeat(3));
        System.out.println(getInvoiceStatus("PAID"));
    }
}
