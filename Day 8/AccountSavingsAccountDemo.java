import java.util.Scanner;

class Account {
    private String name;
    private double value;
    static String bankName = "National Bank";

    public Account(String name, double value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public void calculateInterest() {
        System.out.println("Basic interest: " + this.name + ", value: " + this.value);
        System.out.println("Static value: " + bankName);
    }
}

class SavingsAccount extends Account {
    private String specialDetail;

    public SavingsAccount(String name, double value, String specialDetail) {
        super(name, value);
        this.specialDetail = specialDetail;
    }

    public String getSpecialDetail() { return specialDetail; }
    public void setSpecialDetail(String specialDetail) { this.specialDetail = specialDetail; }

    @Override
    public void calculateInterest() {
        System.out.println("Savings interest: " + getName() + ", value: " + getValue());
        System.out.println("Special detail: " + this.specialDetail);
        System.out.println("Static value: " + bankName);
    }
}

public class AccountSavingsAccountDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter special detail: ");
        String detail = scanner.nextLine();

        Account object = new SavingsAccount(name, value, detail);
        object.calculateInterest();
        scanner.close();
    }
}
