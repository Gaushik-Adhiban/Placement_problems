import java.util.Scanner;
public class HomeLoanEligibility {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        System.out.print("Enter monthly salary: ");
        double salary = scanner.nextDouble();
        if (age >= 21 && salary >= 25000) {
            System.out.println("Eligible for home loan");
        } else {
            System.out.println("Not eligible for home loan");
        }
        scanner.close();
    }
}
