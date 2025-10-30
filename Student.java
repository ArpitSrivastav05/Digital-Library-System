import java.io.Serializable;

public class Student extends User implements Serializable {
    private static final long serialVersionUID = 1L;
    private String course;

    public Student(String userId, String name) {
        super(userId, name);
        this.course = "CSE"; // default
    }

    public Student(String userId, String name, String course) {
        super(userId, name);
        this.course = course;
    }

    @Override
    public String toString() {
        return "Student -> ID: " + getUserId() + ", Name: " + getName() + ", Course: " + course;
    }
}
