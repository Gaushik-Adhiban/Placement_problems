import java.util.Scanner;
public class OnlineShoppingMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter bill amount: ");
                        double amount = scanner.nextDouble();
        System.out.println("Discount: " + discount(amount));
                        System.out.println("Final bill: " + finalBill(amount));
        scanner.close();
    }

    static double discount(double amount) { return amount >= 5000 ? amount * 0.20 : amount >= 2000 ? amount * 0.10 : 0; }
    static double finalBill(double amount) { return amount - discount(amount); }
}
