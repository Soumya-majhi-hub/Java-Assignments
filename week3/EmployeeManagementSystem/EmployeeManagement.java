
import java.util.*;
import java.io.*;

class Employee {

    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
        System.out.println("----------------------");
    }

    String toFileString() {
        return id + "," + name + "," + department + "," + salary;
    }
}

public class EmployeeManagement {

    static ArrayList<Employee> employees = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add Employee
    static void addEmployee() {

        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            for (Employee e : employees) {
                if (e.id == id) {
                    throw new IllegalArgumentException(
                        "Employee ID already exists!");
                }
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = Double.parseDouble(sc.nextLine());

            if (id <= 0 || salary < 0 ||
                name.trim().isEmpty() || dept.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid employee details!");
            }

            employees.add(new Employee(id, name, dept, salary));

            System.out.println("Employee added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numeric values!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // Display Employees
    static void displayEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }

        for (Employee e : employees) {
            e.display();
        }
    }

    // Save Employees to File
    static void saveEmployees() {

        try (BufferedWriter bw =
             new BufferedWriter(new FileWriter("employees.txt"))) {

            for (Employee e : employees) {
                bw.write(e.toFileString());
                bw.newLine();
            }

            System.out.println("Employee data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load Employees from File
    static void loadEmployees() {

        try (BufferedReader br =
             new BufferedReader(new FileReader("employees.txt"))) {

            employees.clear();

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 4) {
                    System.out.println("Skipping invalid record.");
                    continue;
                }

                try {
                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    String dept = data[2];
                    double salary = Double.parseDouble(data[3]);

                    if (id <= 0 || salary < 0 ||
                        name.trim().isEmpty() || dept.trim().isEmpty()) {
                        System.out.println("Skipping invalid record.");
                        continue;
                    }

                    boolean duplicate = false;

                    for (Employee e : employees) {
                        if (e.id == id) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (!duplicate) {
                        employees.add(
                            new Employee(id, name, dept, salary));
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid employee data.");
                }
            }

            System.out.println("Employee data loaded successfully!");

        } catch (FileNotFoundException e) {
            System.out.println("Employee file not found.");
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }

    // Main Method
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Save Employees");
            System.out.println("4. Load Employees");
            System.out.println("5. Exit");

            try {
                System.out.print("Enter your choice: ");
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addEmployee();
                        break;

                    case 2:
                        displayEmployees();
                        break;

                    case 3:
                        saveEmployees();
                        break;

                    case 4:
                        loadEmployees();
                        break;

                    case 5:
                        System.out.println("Thank you!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid menu number!");
            }
        }
    }
}
