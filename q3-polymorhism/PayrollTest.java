/**
 * Name: Phoebe Asase
 * Student ID: 22451642
 */
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Kofi Mensah", "STF-01", 4000.0),
            new HourlyEmployee("Esi Owusu", "STF-02", 25.0, 170.0),
            new CommissionEmployee("Yaw Appiah", "STF-03", 2000.0, 15000.0, 0.05),
            new Intern("Akua Darko", "STF-04")
        };

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println("  " + Payroll.describe(e));
        }

        System.out.printf("Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Bonus (10%%) for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus (15%%) for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));
    }
}