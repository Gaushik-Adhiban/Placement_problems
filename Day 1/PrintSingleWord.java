import java.util.Scanner;
public class PrintSingleWord {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = scanner.next();
        System.out.println("You entered: " + word);
        scanner.close();
    }
}
