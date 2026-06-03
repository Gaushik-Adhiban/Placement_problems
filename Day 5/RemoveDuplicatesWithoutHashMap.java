import java.util.Scanner;
public class RemoveDuplicatesWithoutHashMap {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) { System.out.print("Enter element " + (i + 1) + ": "); arr[i] = scanner.nextInt(); }
        System.out.print("Array without duplicates: ");
        for (int i = 0; i < n; i++) {
            boolean alreadyPrinted = false;
            for (int j = 0; j < i; j++) if (arr[i] == arr[j]) alreadyPrinted = true;
            if (!alreadyPrinted) System.out.print(arr[i] + " ");
        }
        scanner.close();
    }
}
