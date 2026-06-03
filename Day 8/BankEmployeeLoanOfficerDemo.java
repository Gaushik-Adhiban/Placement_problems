import java.util.Scanner;

class BankEmployee {
    private String name;
    private double value;
    static String bankName = "People Bank";

    public BankEmployee(String name, double value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public void doWork() {
        System.out.println("Bank employee work: " + this.name + ", value: " + this.value);
        System.out.println("Static value: " + bankName);
    }
}

class LoanOfficer extends BankEmployee {
    private String specialDetail;

    public LoanOfficer(String name, double value, String specialDetail) {
        super(name, value);
        this.specialDetail = specialDetail;
    }

    public String getSpecialDetail() { return specialDetail; }
    public void setSpecialDetail(String specialDetail) { this.specialDetail = specialDetail; }

    @Override
    public void doWork() {
        System.out.println("Loan officer work: " + getName() + ", value: " + getValue());
        System.out.println("Special detail: " + this.specialDetail);
        System.out.println("Static value: " + bankName);
    }
}

public class BankEmployeeLoanOfficerDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter special detail: ");
        String detail = scanner.nextLine();

        BankEmployee object = new LoanOfficer(name, value, detail);
        object.doWork();
        scanner.close();
    }
}
