import java.util.Scanner;

class UniversityMember {
    private String name;
    private double value;
    static String universityName = "State University";

    public UniversityMember(String name, double value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public void showRole() {
        System.out.println("University member role: " + this.name + ", value: " + this.value);
        System.out.println("Static value: " + universityName);
    }
}

class Professor extends UniversityMember {
    private String specialDetail;

    public Professor(String name, double value, String specialDetail) {
        super(name, value);
        this.specialDetail = specialDetail;
    }

    public String getSpecialDetail() { return specialDetail; }
    public void setSpecialDetail(String specialDetail) { this.specialDetail = specialDetail; }

    @Override
    public void showRole() {
        System.out.println("Professor role: " + getName() + ", value: " + getValue());
        System.out.println("Special detail: " + this.specialDetail);
        System.out.println("Static value: " + universityName);
    }
}

public class UniversityMemberProfessorDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter special detail: ");
        String detail = scanner.nextLine();

        UniversityMember object = new Professor(name, value, detail);
        object.showRole();
        scanner.close();
    }
}
