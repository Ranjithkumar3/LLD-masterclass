package solid.lsp;

public abstract class Employee {
    public final int employeeId;

    public Employee(int employeeId) {
        this.employeeId = employeeId;
    }

    public abstract void calculateSalary();
}
