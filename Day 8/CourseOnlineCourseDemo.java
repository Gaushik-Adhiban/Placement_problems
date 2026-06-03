import java.util.Scanner;

class Course {
    private String name;
    private double value;
    static String platformName = "Learn Online";

    public Course(String name, double value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public void showCourseInfo() {
        System.out.println("Course information: " + this.name + ", value: " + this.value);
        System.out.println("Static value: " + platformName);
    }
}

class OnlineCourse extends Course {
    private String specialDetail;

    public OnlineCourse(String name, double value, String specialDetail) {
        super(name, value);
        this.specialDetail = specialDetail;
    }

    public String getSpecialDetail() { return specialDetail; }
    public void setSpecialDetail(String specialDetail) { this.specialDetail = specialDetail; }

    @Override
    public void showCourseInfo() {
        System.out.println("Online course information: " + getName() + ", value: " + getValue());
        System.out.println("Special detail: " + this.specialDetail);
        System.out.println("Static value: " + platformName);
    }
}

public class CourseOnlineCourseDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter special detail: ");
        String detail = scanner.nextLine();

        Course object = new OnlineCourse(name, value, detail);
        object.showCourseInfo();
        scanner.close();
    }
}
