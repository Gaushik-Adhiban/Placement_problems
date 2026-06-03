import java.util.Scanner;

class Employee {
    private String name;
    private double value;
    static String companyName = "ABC Company";

    public Employee(String name, double value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public void calculateSalary() {
        System.out.println("Base salary: " + this.name + ", value: " + this.value);
        System.out.println("Static value: " + companyName);
    }
}

class Manager extends Employee {
    private String specialDetail;

    public Manager(String name, double value, String specialDetail) {
        super(name, value);
        this.specialDetail = specialDetail;
    }

    public String getSpecialDetail() { return specialDetail; }
    public void setSpecialDetail(String specialDetail) { this.specialDetail = specialDetail; }

    @Override
    public void calculateSalary() {
        System.out.println("Manager salary with allowance: " + getName() + ", value: " + getValue());
        System.out.println("Special detail: " + this.specialDetail);
        System.out.println("Static value: " + companyName);
    }
}

public class EmployeeManagerDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter special detail: ");
        String detail = scanner.nextLine();

        Employee object = new Manager(name, value, detail);
        object.calculateSalary();
        scanner.close();
    }
}
