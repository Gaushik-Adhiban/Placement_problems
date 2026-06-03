import java.util.Scanner;

class Payment {
    private String name;
    private double value;
    static String transactionFee = "2 percent";

    public Payment(String name, double value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public void processPayment() {
        System.out.println("Payment processed: " + this.name + ", value: " + this.value);
        System.out.println("Static value: " + transactionFee);
    }
}

class CardPayment extends Payment {
    private String specialDetail;

    public CardPayment(String name, double value, String specialDetail) {
        super(name, value);
        this.specialDetail = specialDetail;
    }

    public String getSpecialDetail() { return specialDetail; }
    public void setSpecialDetail(String specialDetail) { this.specialDetail = specialDetail; }

    @Override
    public void processPayment() {
        System.out.println("Card payment processed: " + getName() + ", value: " + getValue());
        System.out.println("Special detail: " + this.specialDetail);
        System.out.println("Static value: " + transactionFee);
    }
}

public class PaymentCardPaymentDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter special detail: ");
        String detail = scanner.nextLine();

        Payment object = new CardPayment(name, value, detail);
        object.processPayment();
        scanner.close();
    }
}
