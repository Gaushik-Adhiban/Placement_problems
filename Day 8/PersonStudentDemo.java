import java.util.Scanner;

class Person {
    private String name;
    private double value;
    static String school = "SMVEC";

    public Person(String name, double value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public void introduce() {
        System.out.println("I am a person: " + this.name + ", value: " + this.value);
        System.out.println("Static value: " + school);
    }
}

class Student extends Person {
    private String specialDetail;

    public Student(String name, double value, String specialDetail) {
        super(name, value);
        this.specialDetail = specialDetail;
    }

    public String getSpecialDetail() { return specialDetail; }
    public void setSpecialDetail(String specialDetail) { this.specialDetail = specialDetail; }

    @Override
    public void introduce() {
        System.out.println("I am a student: " + getName() + ", value: " + getValue());
        System.out.println("Special detail: " + this.specialDetail);
        System.out.println("Static value: " + school);
    }
}

public class PersonStudentDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter special detail: ");
        String detail = scanner.nextLine();

        Person object = new Student(name, value, detail);
        object.introduce();
        scanner.close();
    }
}
