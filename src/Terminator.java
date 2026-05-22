//терминатор умеет и стрелять, и летать
public class Terminator extends Robot implements Flyable, Shootable{

    public Terminator(String serialNumber) {
        super(serialNumber);
    }

    @Override
    public void start() {
        System.out.println("Терминатор " + serialNumber + " включился");
    }

    @Override
    public void fly() {
        System.out.println("Терминатор " + serialNumber + " взлетел");
    }

    @Override
    public void shoot() {
        System.out.println("Терминатор " + serialNumber + " делает пиу-пиу");
    }
}
