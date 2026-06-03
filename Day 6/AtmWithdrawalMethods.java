import java.util.Scanner;
public class AtmWithdrawalMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter balance: ");
                        double balance = scanner.nextDouble();
                        System.out.print("Enter withdrawal amount: ");
                        double amount = scanner.nextDouble();
        if (isValid(balance, amount)) System.out.println("Remaining balance: " + updateBalance(balance, amount)); else System.out.println("Invalid withdrawal");
        scanner.close();
    }

    static boolean isValid(double balance, double amount) { return amount > 0 && amount <= balance && amount % 100 == 0; }
    static double updateBalance(double balance, double amount) { return balance - amount; }
}
