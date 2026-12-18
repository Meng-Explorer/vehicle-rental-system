package polymorphism;
public class Department {
    private String name;
    private Employee[] employees;
    private int employeeCount = 0;

    public Department() {
        this("Unknown", 10);
    }

    public Department(String name, int capacity) {
        this.name = name;
        this.employees = new Employee[capacity];
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Invalid input");
        } else {
            this.name = name;
        }
    }

    public Employee[] getEmployees() {
        return employees;
    }

    public int getEmployeeCount() {
        return employeeCount;
    }

    public boolean add(Employee e) {
        if (employeeCount < employees.length) {
            employees[employeeCount++] = e;
            return true;
        }
        System.out.println("Department '" + name + "' is at full capacity.");
        return false;
    }

    public double calculateTotalPayroll() {
        double total = 0.0;
        for (int i = 0; i < employeeCount; i++) {
            total += employees[i].pay();
        }
        return total;
    }

    public void display() {
        System.out.println("  Department: " + getName() + " (" + employeeCount + "/" + employees.length + " employees)");
        for (int i = 0; i < employeeCount; i++) {
            Employee emp = employees[i];
            System.out.printf("    - ID: %s | Name: %-8s | Pay: $%.2f%n", emp.getId(), emp.getName(), emp.pay());
        }
        System.out.printf("    Total Department Payroll: $%.2f%n", calculateTotalPayroll());
    }
}