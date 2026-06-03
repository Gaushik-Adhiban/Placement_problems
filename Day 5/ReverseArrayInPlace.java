import java.util.Scanner;
public class ReverseArrayInPlace {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) { System.out.print("Enter element " + (i + 1) + ": "); arr[i] = scanner.nextInt(); }
        int left = 0, right = n - 1;
        while (left < right) { int temp = arr[left]; arr[left] = arr[right]; arr[right] = temp; left++; right--; }
        System.out.print("Reversed array: ");
        for (int value : arr) System.out.print(value + " ");
        scanner.close();
    }
}
