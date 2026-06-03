import java.util.Scanner;
public class DifferenceOfEvenOddSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) { System.out.print("Enter element " + (i + 1) + ": "); arr[i] = scanner.nextInt(); }
        int even = 0, odd = 0; for (int value : arr) { if (value % 2 == 0) even += value; else odd += value; } int result = even - odd;
        System.out.println("The difference of even and odd sum is: " + result);
        scanner.close();
    }
}
