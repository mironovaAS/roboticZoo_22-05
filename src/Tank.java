//танк умеет стрелять, но не умеет летать
public class Tank extends Robot implements Shootable{

    public Tank(String serialNumber) {
        super(serialNumber);
    }

    @Override
    public void start() {
        System.out.println("Танк " + serialNumber + " включился");
    }

    @Override
    public void shoot() {
        System.out.println("Танк " + serialNumber + " делает пиу-пиу");
    }
}
