import org.junit.jupiter.api.Test;
import solid.lsp.*;

import java.util.ArrayList;
import java.util.List;

public class LSPTest {
    SalaryDisburser salaryDisburser = new SalaryDisburser();

    @Test
    void testLCPViolation() {
        Employee e1 = new FullTimeEmployee(1);
        Employee e2 = new ContractEmployee(2);
        Employee e3 = new InternEmployee(3);
        Employee e4 = new Volunteer(4);

        List<Employee> employees = new ArrayList<>();
        employees.add(e1);
        employees.add(e2);
        employees.add(e3);
        employees.add(e4);

        salaryDisburser.disbureSalaries(employees);
    }
}
