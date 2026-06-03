import java.util.Scanner;

class Product {
    private String name;
    private double value;
    static String gstRate = "18 percent";

    public Product(String name, double value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public void calculatePrice() {
        System.out.println("Product price: " + this.name + ", value: " + this.value);
        System.out.println("Static value: " + gstRate);
    }
}

class DiscountedProduct extends Product {
    private String specialDetail;

    public DiscountedProduct(String name, double value, String specialDetail) {
        super(name, value);
        this.specialDetail = specialDetail;
    }

    public String getSpecialDetail() { return specialDetail; }
    public void setSpecialDetail(String specialDetail) { this.specialDetail = specialDetail; }

    @Override
    public void calculatePrice() {
        System.out.println("Discounted product price: " + getName() + ", value: " + getValue());
        System.out.println("Special detail: " + this.specialDetail);
        System.out.println("Static value: " + gstRate);
    }
}

public class ProductDiscountedProductDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter special detail: ");
        String detail = scanner.nextLine();

        Product object = new DiscountedProduct(name, value, detail);
        object.calculatePrice();
        scanner.close();
    }
}
