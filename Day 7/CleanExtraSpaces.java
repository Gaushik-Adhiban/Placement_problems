import java.util.Scanner;
public class CleanExtraSpaces {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text with extra spaces: ");
        String input = scanner.nextLine();
        System.out.println("Result: " + cleanSpaces(input));
        scanner.close();
    }
    static String cleanSpaces(String text) { return text.trim().replaceAll(" +", " "); }
}
