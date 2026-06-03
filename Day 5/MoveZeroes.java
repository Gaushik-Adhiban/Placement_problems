import java.util.Scanner;
public class MoveZeroes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) { System.out.print("Enter element " + (i + 1) + ": "); arr[i] = scanner.nextInt(); }
        int index = 0;
        for (int value : arr) if (value != 0) arr[index++] = value;
        while (index < n) arr[index++] = 0;
        System.out.print("Array after moving zeroes: ");
        for (int value : arr) System.out.print(value + " ");
        scanner.close();
    }
}
