package Java_Day_05;
class Manager {
    private String name;
    private double salary;
    private String department;

    Manager(String name, double salary, String department) {
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
    }
}

public class MainApp {
    public static void main(String[] args) {
        Manager manager = new Manager("Gauri", 1_000_000, "Comp");
        manager.displayDetails();
    }
}
