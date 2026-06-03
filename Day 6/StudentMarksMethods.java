import java.util.Scanner;
public class StudentMarksMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] marks = new int[5];
                        for (int i = 0; i < 5; i++) { System.out.print("Enter mark " + (i + 1) + ": "); marks[i] = scanner.nextInt(); }
        System.out.println("Total: " + total(marks));
                        System.out.println("Average: " + average(marks));
                        System.out.println(passed(marks) ? "Passed" : "Failed");
        scanner.close();
    }

    static int total(int[] marks) { int sum = 0; for (int mark : marks) sum += mark; return sum; }
    static double average(int[] marks) { return total(marks) / (double) marks.length; }
    static boolean passed(int[] marks) { for (int mark : marks) if (mark < 35) return false; return average(marks) >= 50; }
}
