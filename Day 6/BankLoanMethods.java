import java.util.Scanner;
public class BankLoanMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter age: ");
                        int age = scanner.nextInt();
                        System.out.print("Enter salary: ");
                        double salary = scanner.nextDouble();
        showResult(isEligible(age, salary));
        scanner.close();
    }

    static boolean isEligible(int age, double salary) { return age >= 21 && salary >= 25000; }
    static void showResult(boolean eligible) { System.out.println(eligible ? "Eligible for loan" : "Not eligible for loan"); }
}
