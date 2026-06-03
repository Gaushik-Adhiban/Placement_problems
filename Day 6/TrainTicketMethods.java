import java.util.Scanner;
public class TrainTicketMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of passengers: ");
                        int passengers = scanner.nextInt();
                        System.out.print("Enter fare per passenger: ");
                        double fare = scanner.nextDouble();
        System.out.println("Fare: " + fare(passengers, fare));
                        System.out.println("Total booking cost: " + totalCost(passengers, fare));
        scanner.close();
    }

    static double fare(int passengers, double fare) { return passengers * fare; }
    static double totalCost(int passengers, double fare) { return fare(passengers, fare) + 20; }
}
