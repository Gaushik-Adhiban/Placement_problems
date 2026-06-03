import java.util.Scanner;
public class SimpleInterestWithTotalAmount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter principal amount: ");
        double principal = scanner.nextDouble();
        System.out.print("Enter rate of interest: ");
        double rate = scanner.nextDouble();
        System.out.print("Enter number of years: ");
        double years = scanner.nextDouble();
        double interest = principal * rate * years / 100;
        System.out.println("Simple interest: " + interest);
        System.out.println("Total amount: " + (principal + interest));
        scanner.close();
    }
}
