import java.util.Scanner;
public class BusReservationSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter available seats: ");
        int seats = scanner.nextInt();
        while (seats > 0) {
            System.out.print("Enter tickets to book: ");
            int tickets = scanner.nextInt();
            if (tickets <= seats && tickets > 0) {
                seats -= tickets;
                System.out.println("Booking successful. Seats left: " + seats);
            } else {
                System.out.println("Invalid ticket count");
            }
        }
        System.out.println("Booking closed");
        scanner.close();
    }
}
