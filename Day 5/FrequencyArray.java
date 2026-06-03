import java.util.Scanner;
public class FrequencyArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        boolean[] counted = new boolean[n];
        for (int i = 0; i < n; i++) { System.out.print("Enter element " + (i + 1) + ": "); arr[i] = scanner.nextInt(); }
        for (int i = 0; i < n; i++) {
            if (counted[i]) continue;
            int frequency = 1;
            for (int j = i + 1; j < n; j++) if (arr[i] == arr[j]) { frequency++; counted[j] = true; }
            System.out.println(arr[i] + " occurs " + frequency + " time(s)");
        }
        scanner.close();
    }
}
