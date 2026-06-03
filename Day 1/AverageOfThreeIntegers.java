import java.util.Scanner;
public class AverageOfThreeIntegers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first integer: ");
        int first = scanner.nextInt();
        System.out.print("Enter second integer: ");
        int second = scanner.nextInt();
        System.out.print("Enter third integer: ");
        int third = scanner.nextInt();
        double average = (first + second + third) / 3.0;
        System.out.println("Average: " + average);
        scanner.close();
    }
}
