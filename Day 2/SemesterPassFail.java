import java.util.Scanner;
public class SemesterPassFail {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int total = 0;
        boolean allPassed = true;
        System.out.print("Enter number of subjects: ");
        int subjects = scanner.nextInt();
        for (int i = 1; i <= subjects; i++) {
            System.out.print("Enter mark for subject " + i + ": ");
            int mark = scanner.nextInt();
            total += mark;
            if (mark < 35) {
                allPassed = false;
            }
        }
        double average = total / (double) subjects;
        System.out.println("Average: " + average);
        System.out.println(allPassed && average >= 50 ? "Passed" : "Failed");
        scanner.close();
    }
}
