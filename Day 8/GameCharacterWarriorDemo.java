import java.util.Scanner;

class GameCharacter {
    private String name;
    private double value;
    static String gameSetting = "Arena";

    public GameCharacter(String name, double value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public void attack() {
        System.out.println("Basic attack: " + this.name + ", value: " + this.value);
        System.out.println("Static value: " + gameSetting);
    }
}

class Warrior extends GameCharacter {
    private String specialDetail;

    public Warrior(String name, double value, String specialDetail) {
        super(name, value);
        this.specialDetail = specialDetail;
    }

    public String getSpecialDetail() { return specialDetail; }
    public void setSpecialDetail(String specialDetail) { this.specialDetail = specialDetail; }

    @Override
    public void attack() {
        System.out.println("Warrior attack: " + getName() + ", value: " + getValue());
        System.out.println("Special detail: " + this.specialDetail);
        System.out.println("Static value: " + gameSetting);
    }
}

public class GameCharacterWarriorDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter special detail: ");
        String detail = scanner.nextLine();

        GameCharacter object = new Warrior(name, value, detail);
        object.attack();
        scanner.close();
    }
}
