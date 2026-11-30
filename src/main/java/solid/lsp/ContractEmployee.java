package solid.lsp;

public class ContractEmployee extends Employee {
    public ContractEmployee(int employeeId) {
        super(employeeId);
    }

    @Override
    public void calculateSalary() {
        System.out.println("Contract employee salary calculated");
    }
}
