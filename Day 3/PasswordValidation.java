import java.util.Scanner;
public class PasswordValidation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        boolean hasUppercase = false;
        boolean hasDigit = false;
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (Character.isUpperCase(ch)) hasUppercase = true;
            if (Character.isDigit(ch)) hasDigit = true;
        }
        System.out.println(password.length() >= 8 && hasUppercase && hasDigit ? "Valid password" : "Invalid password");
        scanner.close();
    }
}
