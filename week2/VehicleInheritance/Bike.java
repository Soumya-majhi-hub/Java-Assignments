
public class Bike extends Vehicle {

    @Override
    void start() {
        System.out.println("Bike starts with a self-start button.");
    }

    @Override
    void displayInfo() {
        System.out.println("This is a Bike.");
    }
}
