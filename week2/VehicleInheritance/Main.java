
public class Main {
    public static void main(String[] args) {

        Car car = new Car();
        Bike bike = new Bike();

        System.out.println("Car Information:");
        car.displayInfo();
        car.start();

        System.out.println();

        System.out.println("Bike Information:");
        bike.displayInfo();
        bike.start();
    }
}
