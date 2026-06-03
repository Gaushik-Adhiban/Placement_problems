import java.util.Scanner;
public class ExtractFirstName {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter full name: ");
        String input = scanner.nextLine();
        System.out.println("Result: " + firstName(input));
        scanner.close();
    }
    static String firstName(String name) { String[] parts = name.trim().split(" "); return parts[0]; }
}
