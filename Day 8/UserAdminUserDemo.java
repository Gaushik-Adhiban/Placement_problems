import java.util.Scanner;

class User {
    private String name;
    private double value;
    static String systemName = "Portal System";

    public User(String name, double value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public void showAccess() {
        System.out.println("User access: " + this.name + ", value: " + this.value);
        System.out.println("Static value: " + systemName);
    }
}

class AdminUser extends User {
    private String specialDetail;

    public AdminUser(String name, double value, String specialDetail) {
        super(name, value);
        this.specialDetail = specialDetail;
    }

    public String getSpecialDetail() { return specialDetail; }
    public void setSpecialDetail(String specialDetail) { this.specialDetail = specialDetail; }

    @Override
    public void showAccess() {
        System.out.println("Admin access: " + getName() + ", value: " + getValue());
        System.out.println("Special detail: " + this.specialDetail);
        System.out.println("Static value: " + systemName);
    }
}

public class UserAdminUserDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter special detail: ");
        String detail = scanner.nextLine();

        User object = new AdminUser(name, value, detail);
        object.showAccess();
        scanner.close();
    }
}
