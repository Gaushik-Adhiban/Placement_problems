import java.util.Scanner;
public class MobileRechargeMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter recharge amount: ");
                        double amount = scanner.nextDouble();
        System.out.println("Cashback: " + cashback(amount));
                        System.out.println("Effective recharge value: " + effectiveValue(amount));
        scanner.close();
    }

    static double cashback(double amount) { return amount >= 500 ? amount * 0.05 : amount * 0.02; }
    static double effectiveValue(double amount) { return amount + cashback(amount); }
}
