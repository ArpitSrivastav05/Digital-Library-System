import java.io.Serializable;

public class Librarian extends User implements Serializable {
    private static final long serialVersionUID = 1L;
    private String employeeId;

    public Librarian(String userId, String name) {
        super(userId, name);
        this.employeeId = "LIB" + userId;
    }

    public Librarian(String userId, String name, String employeeId) {
        super(userId, name);
        this.employeeId = employeeId;
    }

    @Override
    public String toString() {
        return "Librarian -> ID: " + getUserId() + ", Name: " + getName() + ", EmployeeID: " + employeeId;
    }
}
