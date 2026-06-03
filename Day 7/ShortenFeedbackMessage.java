import java.util.Scanner;
public class ShortenFeedbackMessage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter feedback message: ");
        String input = scanner.nextLine();
        System.out.println("Result: " + shorten(input));
        scanner.close();
    }
    static String shorten(String message) { return message.length() > 100 ? message.substring(0, 100) + "..." : message; }
}
