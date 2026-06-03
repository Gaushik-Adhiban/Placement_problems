import java.util.Scanner;
public class RemoveHyphensFromProductCode {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter product code: ");
        String input = scanner.nextLine();
        System.out.println("Result: " + removeHyphens(input));
        scanner.close();
    }
    static String removeHyphens(String code) { return code.replace("-", ""); }
}
