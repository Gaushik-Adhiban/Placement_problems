import java.util.Scanner;
public class MovieTicketMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter adult tickets: ");
                        int adults = scanner.nextInt();
                        System.out.print("Enter child tickets: ");
                        int children = scanner.nextInt();
        double total = totalCost(adults, children);
                        System.out.println("Total cost: " + total);
                        System.out.println("Final cost: " + (total - discount(total)));
        scanner.close();
    }

    static double totalCost(int adults, int children) { return adults * 200 + children * 100; }
    static double discount(double amount) { return amount > 1000 ? amount * 0.10 : 0; }
}
