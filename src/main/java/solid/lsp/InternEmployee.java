package solid.lsp;

public class InternEmployee extends Employee {
    public InternEmployee(int employeeId) {
        super(employeeId);
    }

    @Override
    public void calculateSalary() {
        System.out.println("Intern salary calculated");
    }
}
