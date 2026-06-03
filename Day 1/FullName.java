import java.util.Scanner;
public class FullName {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first name: ");
        String firstName = scanner.next();
        System.out.print("Enter last name: ");
        String lastName = scanner.next();
        System.out.println("Full name: " + firstName + " " + lastName);
        scanner.close();
    }
}
