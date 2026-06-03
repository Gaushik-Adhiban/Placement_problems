import java.util.Scanner;
public class LoginAttempts {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String correctPassword = "Java123";
        boolean success = false;
        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("Enter password: ");
            String password = scanner.nextLine();
            if (password.equals(correctPassword)) {
                success = true;
                break;
            }
            System.out.println("Wrong password");
        }
        System.out.println(success ? "Login successful" : "Account locked");
        scanner.close();
    }
}
