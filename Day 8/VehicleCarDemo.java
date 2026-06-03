import java.util.Scanner;

class Vehicle {
    private String name;
    private double value;
    static String showroomName = "City Showroom";

    public Vehicle(String name, double value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public void display() {
        System.out.println("Vehicle details: " + this.name + ", value: " + this.value);
        System.out.println("Static value: " + showroomName);
    }
}

class Car extends Vehicle {
    private String specialDetail;

    public Car(String name, double value, String specialDetail) {
        super(name, value);
        this.specialDetail = specialDetail;
    }

    public String getSpecialDetail() { return specialDetail; }
    public void setSpecialDetail(String specialDetail) { this.specialDetail = specialDetail; }

    @Override
    public void display() {
        System.out.println("Car details: " + getName() + ", value: " + getValue());
        System.out.println("Special detail: " + this.specialDetail);
        System.out.println("Static value: " + showroomName);
    }
}

public class VehicleCarDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter special detail: ");
        String detail = scanner.nextLine();

        Vehicle object = new Car(name, value, detail);
        object.display();
        scanner.close();
    }
}
