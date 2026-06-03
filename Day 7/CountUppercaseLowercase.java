import java.util.Scanner;
public class CountUppercaseLowercase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter paragraph: ");
        String text = scanner.nextLine();
        System.out.println("Uppercase letters: " + countUppercase(text));
        System.out.println("Lowercase letters: " + countLowercase(text));
        scanner.close();
    }
    static int countUppercase(String text) { int count = 0; for (int i = 0; i < text.length(); i++) if (Character.isUpperCase(text.charAt(i))) count++; return count; }
    static int countLowercase(String text) { int count = 0; for (int i = 0; i < text.length(); i++) if (Character.isLowerCase(text.charAt(i))) count++; return count; }
}
