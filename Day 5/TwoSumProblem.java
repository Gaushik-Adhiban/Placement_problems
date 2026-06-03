import java.util.Scanner;
public class TwoSumProblem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) { System.out.print("Enter element " + (i + 1) + ": "); arr[i] = scanner.nextInt(); }
        System.out.print("Enter target sum: ");
        int target = scanner.nextInt();
        boolean found = false;
        for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) if (arr[i] + arr[j] == target) { System.out.println("Indexes: " + i + " and " + j); found = true; }
        if (!found) System.out.println("No pair found");
        scanner.close();
    }
}
