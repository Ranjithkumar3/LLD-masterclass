package solid.lsp;

public class Volunteer extends Employee {
    public Volunteer(int employeeId) {
        super(employeeId);
    }

    @Override
    public void calculateSalary() {
        throw new RuntimeException("Volunteers don't draw salary!");
    }
}
