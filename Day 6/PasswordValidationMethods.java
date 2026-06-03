import java.util.Scanner;
public class PasswordValidationMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter password: ");
                        String password = scanner.nextLine();
        System.out.println(hasValidLength(password) && hasDigit(password) ? "Valid password" : "Invalid password");
        scanner.close();
    }

    static boolean hasValidLength(String password) { return password.length() >= 8; }
    static boolean hasDigit(String password) { for (int i = 0; i < password.length(); i++) if (Character.isDigit(password.charAt(i))) return true; return false; }
}
