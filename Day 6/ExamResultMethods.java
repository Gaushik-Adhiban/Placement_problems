import java.util.Scanner;
public class ExamResultMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter total marks obtained: ");
                        double marks = scanner.nextDouble();
                        System.out.print("Enter maximum marks: ");
                        double maximum = scanner.nextDouble();
        display(percentage(marks, maximum));
        scanner.close();
    }

    static double percentage(double marks, double maximum) { return marks * 100 / maximum; }
    static char grade(double percent) { if (percent >= 90) return 'A'; if (percent >= 75) return 'B'; if (percent >= 50) return 'C'; return 'F'; }
    static void display(double percent) { System.out.println("Percentage: " + percent); System.out.println("Grade: " + grade(percent)); }
}
