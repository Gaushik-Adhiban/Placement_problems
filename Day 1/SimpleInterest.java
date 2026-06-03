import java.util.Scanner;
public class SimpleInterest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter principal: ");
        int principal = scanner.nextInt();
        System.out.print("Enter rate: ");
        int rate = scanner.nextInt();
        System.out.print("Enter time in years: ");
        int time = scanner.nextInt();
        double interest = (principal * rate * time) / 100.0;
        System.out.println("Simple interest: " + interest);
        scanner.close();
    }
}
