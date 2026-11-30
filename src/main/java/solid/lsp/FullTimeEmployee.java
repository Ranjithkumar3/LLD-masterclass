package solid.lsp;

public class FullTimeEmployee extends Employee {
    public FullTimeEmployee(int employeeId) {
        super(employeeId);
    }

    @Override
    public void calculateSalary() {
        System.out.println("FTE salary calculated");
    }
}
