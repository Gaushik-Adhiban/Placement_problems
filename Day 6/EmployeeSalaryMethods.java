import java.util.Scanner;
public class EmployeeSalaryMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter basic salary: ");
                        double basic = scanner.nextDouble();
        System.out.println("HRA: " + hra(basic));
                        System.out.println("DA: " + da(basic));
                        System.out.println("Gross salary: " + gross(basic));
        scanner.close();
    }

    static double hra(double basic) { return basic * 0.20; }
    static double da(double basic) { return basic * 0.10; }
    static double gross(double basic) { return basic + hra(basic) + da(basic); }
}
