import java.util.Scanner;
public class SeparateEmployeeId {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter employee ID: ");
        String input = scanner.nextLine();
        System.out.println("Result: " + separate(input));
        scanner.close();
    }
    static String separate(String id) { String letters = ""; String numbers = ""; for (int i = 0; i < id.length(); i++) { char ch = id.charAt(i); if (Character.isLetter(ch)) letters += ch; if (Character.isDigit(ch)) numbers += ch; } return "Letters: " + letters + ", Numbers: " + numbers; }
}
