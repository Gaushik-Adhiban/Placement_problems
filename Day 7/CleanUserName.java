import java.util.Scanner;
public class CleanUserName {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name with spaces: ");
        String input = scanner.nextLine();
        System.out.println("Result: " + clean(input));
        scanner.close();
    }
    static String clean(String text) { return text.trim(); }
}
