import java.util.Scanner;
public class FindTargetElement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) { System.out.print("Enter element " + (i + 1) + ": "); arr[i] = scanner.nextInt(); }
        System.out.print("Enter target: ");
        int target = scanner.nextInt();
        int index = -1;
        for (int i = 0; i < n; i++) if (arr[i] == target) { index = i; break; }
        System.out.println(index == -1 ? "Target not found" : "Target found at index: " + index);
        scanner.close();
    }
}
