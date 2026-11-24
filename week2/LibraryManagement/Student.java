
public class Student extends User {

    public Student(String name, int userId) {
        super(name, userId);
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Student");
        System.out.println("Name: " + getName());
        System.out.println("User ID: " + getUserId());
    }
}
