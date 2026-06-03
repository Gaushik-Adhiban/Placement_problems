import java.util.Scanner;
public class ReverseSentenceUsingStringBuilder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        String input = scanner.nextLine();
        System.out.println("Result: " + reverse(input));
        scanner.close();
    }
    static String reverse(String sentence) { return new StringBuilder(sentence).reverse().toString(); }
}
