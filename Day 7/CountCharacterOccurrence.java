import java.util.Scanner;
public class CountCharacterOccurrence {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        String sentence = scanner.nextLine();
        System.out.print("Enter character to count: ");
        char ch = scanner.next().charAt(0);
        System.out.println("Occurrence count: " + count(sentence, ch));
        scanner.close();
    }
    static int count(String text, char ch) { int total = 0; for (int i = 0; i < text.length(); i++) if (text.charAt(i) == ch) total++; return total; }
}
