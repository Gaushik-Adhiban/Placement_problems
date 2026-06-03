import java.util.Scanner;

class FoodOrder {
    private String name;
    private double value;
    static String deliveryCharge = "40";

    public FoodOrder(String name, double value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public void calculateBill() {
        System.out.println("Food order bill: " + this.name + ", value: " + this.value);
        System.out.println("Static value: " + deliveryCharge);
    }
}

class ExpressFoodOrder extends FoodOrder {
    private String specialDetail;

    public ExpressFoodOrder(String name, double value, String specialDetail) {
        super(name, value);
        this.specialDetail = specialDetail;
    }

    public String getSpecialDetail() { return specialDetail; }
    public void setSpecialDetail(String specialDetail) { this.specialDetail = specialDetail; }

    @Override
    public void calculateBill() {
        System.out.println("Express food order bill: " + getName() + ", value: " + getValue());
        System.out.println("Special detail: " + this.specialDetail);
        System.out.println("Static value: " + deliveryCharge);
    }
}

public class FoodOrderExpressFoodOrderDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter special detail: ");
        String detail = scanner.nextLine();

        FoodOrder object = new ExpressFoodOrder(name, value, detail);
        object.calculateBill();
        scanner.close();
    }
}
