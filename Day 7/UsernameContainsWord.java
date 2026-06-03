import java.util.Scanner;
public class UsernameContainsWord {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter word to search: ");
        String word = scanner.nextLine();
        System.out.println(containsWord(username, word) ? "Username contains the word" : "Username does not contain the word");
        scanner.close();
    }
    static boolean containsWord(String username, String word) { return username.toLowerCase().contains(word.toLowerCase()); }
}
