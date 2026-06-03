import java.util.Scanner;
public class TrafficSignalSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter signal color: ");
        String color = scanner.nextLine().toLowerCase();
        if (color.equals("red")) {
            System.out.println("Stop");
        } else if (color.equals("yellow")) {
            System.out.println("Get ready");
        } else if (color.equals("green")) {
            System.out.println("Go");
        } else {
            System.out.println("Invalid signal color");
        }
        scanner.close();
    }
}
