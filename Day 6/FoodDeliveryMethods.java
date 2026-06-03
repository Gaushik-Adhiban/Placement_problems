import java.util.Scanner;
public class FoodDeliveryMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter food amount: ");
                        double amount = scanner.nextDouble();
                        System.out.print("Enter distance in km: ");
                        double distance = scanner.nextDouble();
        System.out.println("Delivery charge: " + deliveryCharge(distance));
                        System.out.println("Final payable amount: " + finalAmount(amount, distance));
        scanner.close();
    }

    static double deliveryCharge(double distance) { return distance <= 5 ? 30 : 30 + (distance - 5) * 10; }
    static double finalAmount(double amount, double distance) { return amount + deliveryCharge(distance); }
}
