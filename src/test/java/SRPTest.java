import org.junit.jupiter.api.Test;
import solid.srp.BiodataRetriever;
import solid.srp.Employee;
import solid.srp.PerformanceEvaluator;
import solid.srp.SalaryGenerator;

public class SRPTest {
    SalaryGenerator salaryGenerator = new SalaryGenerator();
    PerformanceEvaluator performanceEvaluator = new PerformanceEvaluator();
    BiodataRetriever biodataRetriever = new BiodataRetriever();

    @Test
    void testPerformanceEvaluator() {
        Employee e = new Employee();
        salaryGenerator.calculateSalary(e);
        performanceEvaluator.printPerformanceReport(e);
        biodataRetriever.retrieveBiodata(e);
    }
}
