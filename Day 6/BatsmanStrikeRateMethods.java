import java.util.Scanner;
public class BatsmanStrikeRateMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter fours: ");
                        int fours = scanner.nextInt();
                        System.out.print("Enter sixes: ");
                        int sixes = scanner.nextInt();
                        System.out.print("Enter other runs: ");
                        int otherRuns = scanner.nextInt();
                        System.out.print("Enter balls faced: ");
                        int balls = scanner.nextInt();
        int runs = totalRuns(fours, sixes, otherRuns);
                        System.out.println("Total runs: " + runs);
                        System.out.println("Strike rate: " + strikeRate(runs, balls));
        scanner.close();
    }

    static int totalRuns(int fours, int sixes, int otherRuns) { return fours * 4 + sixes * 6 + otherRuns; }
    static double strikeRate(int runs, int balls) { return balls == 0 ? 0 : runs * 100.0 / balls; }
}
