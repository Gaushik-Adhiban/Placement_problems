import java.util.Scanner;
public class EvenSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) { System.out.print("Enter element " + (i + 1) + ": "); arr[i] = scanner.nextInt(); }
        int result = 0; for (int value : arr) if (value % 2 == 0) result += value;
        System.out.println("The sum of even elements is: " + result);
        scanner.close();
    }
}
