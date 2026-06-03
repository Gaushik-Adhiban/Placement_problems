import java.util.Scanner;
public class SumOfTwoIntegers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first integer: ");
        int first = scanner.nextInt();
        System.out.print("Enter second integer: ");
        int second = scanner.nextInt();
        System.out.println("Sum: " + (first + second));
        scanner.close();
    }
}
