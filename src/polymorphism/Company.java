package polymorphism;
public class Company {
    private String name;
    private Department[] departments;
    private int departmentCount = 0;

    public Company(String name, int maxDepartments) {
        this.name = name;
        this.departments = new Department[maxDepartments];
    }

    public String getName() {
        return name;
    }

    public boolean addDepartment(String deptName, int capacity) {
        if (departmentCount < departments.length) {
            departments[departmentCount++] = new Department(deptName, capacity);
            return true;
        }
        System.out.println("Cannot add department. Company capacity reached.");
        return false;
    }

    public Department getDepartment(String deptName) {
        for (int i = 0; i < departmentCount; i++) {
            if (departments[i].getName().equalsIgnoreCase(deptName)) {
                return departments[i];
            }
        }
        return null;
    }

    public void displayCompanyInfo() {
        System.out.println("========================================");
        System.out.println("Company: " + name);
        System.out.println("========================================");
        double companyTotalPayroll = 0.0;
        for (int i = 0; i < departmentCount; i++) {
            departments[i].display();
            companyTotalPayroll += departments[i].calculateTotalPayroll();
            System.out.println();
        }
        System.out.printf("Total Company Payroll: $%.2f%n", companyTotalPayroll);
        System.out.println("========================================");
    }
}
