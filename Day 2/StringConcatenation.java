import java.util.Scanner;
public class StringConcatenation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String first = scanner.next();
        System.out.print("Enter second string: ");
        String second = scanner.next();
        System.out.println("Concatenated string: " + first + second);
        scanner.close();
    }
}
