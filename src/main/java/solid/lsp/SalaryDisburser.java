package solid.lsp;

import java.util.List;

public class SalaryDisburser {
    public void disbureSalaries(List<Employee> employees) {
        for(Employee e : employees) {
            //Here, the below condition forces this class to depend on concretions
            //Volunteer shoudln't have been extended employee in the first place because
            //it is not a strict is-a relationship
            if(e instanceof Volunteer) continue;
            e.calculateSalary();
        }
    }
}
