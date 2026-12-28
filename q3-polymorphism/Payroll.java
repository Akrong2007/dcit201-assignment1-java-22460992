// Name: Ebenezer Akrong | Student ID: 22460992 | Question 3
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee employee : staff) {
            total += employee.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee hourly) {
            return e.getName() + " worked " + hourly.getHoursWorked() + " hours.";
        }
        if (e instanceof CommissionEmployee commission) {
            return e.getName() + " sold GHS " + commission.getSalesTotal() + ".";
        }
        return e.getName() + " is on a fixed amount.";
    }
}
