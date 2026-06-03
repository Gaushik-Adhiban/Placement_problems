import java.util.Scanner;

class Patient {
    private String name;
    private double value;
    static String hospitalName = "City Hospital";

    public Patient(String name, double value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public void calculateBill() {
        System.out.println("Patient bill: " + this.name + ", value: " + this.value);
        System.out.println("Static value: " + hospitalName);
    }
}

class InPatient extends Patient {
    private String specialDetail;

    public InPatient(String name, double value, String specialDetail) {
        super(name, value);
        this.specialDetail = specialDetail;
    }

    public String getSpecialDetail() { return specialDetail; }
    public void setSpecialDetail(String specialDetail) { this.specialDetail = specialDetail; }

    @Override
    public void calculateBill() {
        System.out.println("In-patient bill: " + getName() + ", value: " + getValue());
        System.out.println("Special detail: " + this.specialDetail);
        System.out.println("Static value: " + hospitalName);
    }
}

public class PatientInPatientDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter special detail: ");
        String detail = scanner.nextLine();

        Patient object = new InPatient(name, value, detail);
        object.calculateBill();
        scanner.close();
    }
}
