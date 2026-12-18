package homework5;

public class Employee {
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        setId(id);
        setName(name);
        setSalary(salary);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be a positive number.");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (name.contains(",")) {
            throw new IllegalArgumentException("Name cannot contain commas.");
        }
        this.name = name.trim();
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary < 0) {
            throw new IllegalArgumentException("Salary must be zero or more.");
        }
        this.salary = salary;
    }

    public String toCsvLine() {
        return id + "," + name + "," + salary;
    }

    public void printRow() {
        System.out.printf("%-4d %-10s $%.2f%n", id, name, salary);
    }
}
