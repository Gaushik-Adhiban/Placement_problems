import java.util.Scanner;
public class ExtractFileName {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter file name with extension: ");
        String input = scanner.nextLine();
        System.out.println("Result: " + fileName(input));
        scanner.close();
    }
    static String fileName(String name) { int dot = name.lastIndexOf('.'); return dot == -1 ? name : name.substring(0, dot); }
}
