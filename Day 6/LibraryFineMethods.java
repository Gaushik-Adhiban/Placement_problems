import java.util.Scanner;
public class LibraryFineMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter late days: ");
                        int days = scanner.nextInt();
        displayFine(fine(days));
        scanner.close();
    }

    static double fine(int days) { return days <= 0 ? 0 : days * 5; }
    static void displayFine(double fine) { System.out.println("Fine amount: " + fine); }
}
