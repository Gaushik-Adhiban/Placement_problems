import java.util.Scanner;

class Book {
    private String name;
    private double value;
    static String libraryName = "Central Library";

    public Book(String name, double value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public void displayInfo() {
        System.out.println("Book information: " + this.name + ", value: " + this.value);
        System.out.println("Static value: " + libraryName);
    }
}

class EBook extends Book {
    private String specialDetail;

    public EBook(String name, double value, String specialDetail) {
        super(name, value);
        this.specialDetail = specialDetail;
    }

    public String getSpecialDetail() { return specialDetail; }
    public void setSpecialDetail(String specialDetail) { this.specialDetail = specialDetail; }

    @Override
    public void displayInfo() {
        System.out.println("EBook information: " + getName() + ", value: " + getValue());
        System.out.println("Special detail: " + this.specialDetail);
        System.out.println("Static value: " + libraryName);
    }
}

public class BookEBookDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter special detail: ");
        String detail = scanner.nextLine();

        Book object = new EBook(name, value, detail);
        object.displayInfo();
        scanner.close();
    }
}
