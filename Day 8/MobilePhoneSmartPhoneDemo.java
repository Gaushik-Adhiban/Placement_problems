import java.util.Scanner;

class MobilePhone {
    private String name;
    private double value;
    static String manufacturerName = "Tech Mobiles";

    public MobilePhone(String name, double value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public void showFeature() {
        System.out.println("Mobile feature: " + this.name + ", value: " + this.value);
        System.out.println("Static value: " + manufacturerName);
    }
}

class SmartPhone extends MobilePhone {
    private String specialDetail;

    public SmartPhone(String name, double value, String specialDetail) {
        super(name, value);
        this.specialDetail = specialDetail;
    }

    public String getSpecialDetail() { return specialDetail; }
    public void setSpecialDetail(String specialDetail) { this.specialDetail = specialDetail; }

    @Override
    public void showFeature() {
        System.out.println("Smart phone feature: " + getName() + ", value: " + getValue());
        System.out.println("Special detail: " + this.specialDetail);
        System.out.println("Static value: " + manufacturerName);
    }
}

public class MobilePhoneSmartPhoneDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter special detail: ");
        String detail = scanner.nextLine();

        MobilePhone object = new SmartPhone(name, value, detail);
        object.showFeature();
        scanner.close();
    }
}
