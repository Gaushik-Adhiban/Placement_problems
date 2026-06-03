import java.util.Scanner;

class HotelRoom {
    private String name;
    private double value;
    static String hotelName = "Grand Hotel";

    public HotelRoom(String name, double value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public void calculateRoomCharge() {
        System.out.println("Room charge: " + this.name + ", value: " + this.value);
        System.out.println("Static value: " + hotelName);
    }
}

class LuxuryRoom extends HotelRoom {
    private String specialDetail;

    public LuxuryRoom(String name, double value, String specialDetail) {
        super(name, value);
        this.specialDetail = specialDetail;
    }

    public String getSpecialDetail() { return specialDetail; }
    public void setSpecialDetail(String specialDetail) { this.specialDetail = specialDetail; }

    @Override
    public void calculateRoomCharge() {
        System.out.println("Luxury room charge: " + getName() + ", value: " + getValue());
        System.out.println("Special detail: " + this.specialDetail);
        System.out.println("Static value: " + hotelName);
    }
}

public class HotelRoomLuxuryRoomDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter special detail: ");
        String detail = scanner.nextLine();

        HotelRoom object = new LuxuryRoom(name, value, detail);
        object.calculateRoomCharge();
        scanner.close();
    }
}
