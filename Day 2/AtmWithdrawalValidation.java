import java.util.Scanner;
public class AtmWithdrawalValidation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter account balance: ");
        double balance = scanner.nextDouble();
        System.out.print("Enter withdrawal amount: ");
        int amount = scanner.nextInt();
        if (amount > 0 && amount % 100 == 0 && amount <= balance) {
            System.out.println("Withdrawal successful");
            System.out.println("Remaining balance: " + (balance - amount));
        } else {
            System.out.println("Withdrawal cannot be processed");
        }
        scanner.close();
    }
}
