import java.util.Scanner;
public class MinValueOfArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) { System.out.print("Enter element " + (i + 1) + ": "); arr[i] = scanner.nextInt(); }
        int result = arr[0]; for (int value : arr) if (value < result) result = value;
        System.out.println("The minimum is: " + result);
        scanner.close();
    }
}
