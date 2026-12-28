// Name: Ebenezer Akrong | Student ID: 22460992 | Question 3
import java.util.Locale;

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "S001", 5000),
            new HourlyEmployee("Kojo Asare", "H002", 20, 170),
            new CommissionEmployee("Esi Boateng", "C003", 2000, 10000, 0.05),
            new Intern("Yaw Owusu", "I004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }
        System.out.printf(Locale.US, "Total payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));
        System.out.printf(Locale.US, "Default bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));
        System.out.printf(Locale.US, "15%% bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
