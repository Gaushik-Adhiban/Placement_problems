import java.util.Scanner;
public class PalindromeUsingStringBuilder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter word: ");
        String input = scanner.nextLine();
        System.out.println("Result: " + String.valueOf(isPalindrome(input)));
        scanner.close();
    }
    static boolean isPalindrome(String word) { StringBuilder builder = new StringBuilder(word); return word.equalsIgnoreCase(builder.reverse().toString()); }
}
