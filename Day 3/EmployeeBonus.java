import java.util.Scanner;
public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter salary: ");
        double salary = scanner.nextDouble();
        System.out.print("Enter years of experience: ");
        int experience = scanner.nextInt();
        double bonus = experience > 5 ? salary * 0.20 : salary * 0.10;
        System.out.println("Final salary: " + (salary + bonus));
        scanner.close();
    }
}
