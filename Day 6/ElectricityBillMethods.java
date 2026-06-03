import java.util.Scanner;
public class ElectricityBillMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter units consumed: ");
                        int units = scanner.nextInt();
        displayBill(calculateBill(units));
        scanner.close();
    }

    static double calculateBill(int units) { if (units <= 100) return units * 1.5; if (units <= 200) return 150 + (units - 100) * 2.5; return 400 + (units - 200) * 4.0; }
    static void displayBill(double bill) { System.out.println("Electricity bill: " + bill); }
}
