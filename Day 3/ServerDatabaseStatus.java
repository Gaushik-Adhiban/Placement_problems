import java.util.Scanner;
public class ServerDatabaseStatus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Is server running? (true/false): ");
        boolean server = scanner.nextBoolean();
        System.out.print("Is database running? (true/false): ");
        boolean database = scanner.nextBoolean();
        if (server && database) System.out.println("System is working normally");
        else if (server) System.out.println("Database is down");
        else if (database) System.out.println("Server is down");
        else System.out.println("Server and database are down");
        scanner.close();
    }
}
