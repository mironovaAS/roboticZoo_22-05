public abstract class Robot {
    //поля класса - переменные - данные
    protected String serialNumber;

    //конструктор - создание объекта и инициализация переменых/полях
    public Robot(String serialNumber){
        this.serialNumber = serialNumber;
    }

    //методы - поведение - изменение данных
    abstract void start();
}
