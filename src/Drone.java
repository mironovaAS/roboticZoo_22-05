//дрон умеет только летать
public class Drone extends Robot implements Flyable{

    public String serialNumber;

    public Drone(String serialNumber) {
        super(serialNumber);
        this.serialNumber = "10";
    }

    @Override
     public void start() {
        System.out.println("Дрон " + super.serialNumber + " включился");
    }

    @Override
    public void fly() {
        System.out.println("Дрон " + this.serialNumber + " взлетел");
    }
}
