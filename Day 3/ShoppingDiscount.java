import java.util.Scanner;
public class ShoppingDiscount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter purchase amount: ");
        double amount = scanner.nextDouble();
        double discount = amount >= 5000 ? amount * 0.20 : amount >= 2000 ? amount * 0.10 : amount * 0.05;
        System.out.println("Discount: " + discount);
        System.out.println("Final payable amount: " + (amount - discount));
        scanner.close();
    }
}
