import java.util.Scanner;
public class MovieTicketCategory {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        if (age < 5) {
            System.out.println("Free ticket, amount: 0");
        } else if (age <= 18) {
            System.out.println("Child ticket, amount: 100");
        } else {
            System.out.println("Adult ticket, amount: 200");
        }
        scanner.close();
    }
}
