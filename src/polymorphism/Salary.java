package polymorphism;
public class Salary extends Employee {
    private double salary;

    public Salary() {
        super();
        this.salary = 0.0;
    }

    public Salary(String id, String name, double salary) {
        super(id, name);
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public double pay() {
        return salary;
    }
}