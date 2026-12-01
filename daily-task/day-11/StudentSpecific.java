import java.util.Objects;

public class StudentSpecific {

    private int id;
    private String name;
    private String department;

    // Parameterized constructor
    public StudentSpecific(int id, String name, String department) {
        setId(id);
        setName(name);
        this.department = department;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    // Setters with validation
    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Id must be positive.");
        }
        this.id = id;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or blank.");
        }
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    // equals() based on id
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof StudentSpecific)) {
            return false;
        }

        StudentSpecific other = (StudentSpecific) obj;
        return this.id == other.id;
    }

    // hashCode() based on id
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}