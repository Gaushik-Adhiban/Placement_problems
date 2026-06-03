import java.util.Scanner;
public class CountCharactersExcludingSpaces {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        String input = scanner.nextLine();
        System.out.println("Result: " + String.valueOf(countCharacters(input)));
        scanner.close();
    }
    static int countCharacters(String text) { int count = 0; for (int i = 0; i < text.length(); i++) if (text.charAt(i) != ' ') count++; return count; }
}
