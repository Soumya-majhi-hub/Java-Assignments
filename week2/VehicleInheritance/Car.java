
public class Car extends Vehicle {

    @Override
    void start() {
        System.out.println("Car starts with a key.");
    }

    @Override
    void displayInfo() {
        System.out.println("This is a Car.");
    }
}
