import java.util.Scanner;

class Notification {
    private String name;
    private double value;
    static String senderName = "System Mailer";

    public Notification(String name, double value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public void send() {
        System.out.println("Notification sent: " + this.name + ", value: " + this.value);
        System.out.println("Static value: " + senderName);
    }
}

class EmailNotification extends Notification {
    private String specialDetail;

    public EmailNotification(String name, double value, String specialDetail) {
        super(name, value);
        this.specialDetail = specialDetail;
    }

    public String getSpecialDetail() { return specialDetail; }
    public void setSpecialDetail(String specialDetail) { this.specialDetail = specialDetail; }

    @Override
    public void send() {
        System.out.println("Email notification sent: " + getName() + ", value: " + getValue());
        System.out.println("Special detail: " + this.specialDetail);
        System.out.println("Static value: " + senderName);
    }
}

public class NotificationEmailNotificationDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter special detail: ");
        String detail = scanner.nextLine();

        Notification object = new EmailNotification(name, value, detail);
        object.send();
        scanner.close();
    }
}
