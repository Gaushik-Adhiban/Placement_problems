import java.util.Scanner;
public class CleanPhoneNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter phone number with spaces: ");
        String input = scanner.nextLine();
        System.out.println("Result: " + cleanPhone(input));
        scanner.close();
    }
    static String cleanPhone(String phone) { return phone.replace(" ", ""); }
}
