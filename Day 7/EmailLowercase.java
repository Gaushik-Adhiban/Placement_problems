import java.util.Scanner;
public class EmailLowercase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter email: ");
        String input = scanner.nextLine();
        System.out.println("Result: " + toLower(input));
        scanner.close();
    }
    static String toLower(String email) { return email.toLowerCase(); }
}
