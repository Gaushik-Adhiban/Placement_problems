import java.util.Scanner;
public class FitnessAppMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter daily steps: ");
                        int steps = scanner.nextInt();
        System.out.println("Distance walked in km: " + distance(steps));
                        System.out.println("Calories burned: " + calories(steps));
        scanner.close();
    }

    static double distance(int steps) { return steps * 0.0008; }
    static double calories(int steps) { return steps * 0.04; }
}
