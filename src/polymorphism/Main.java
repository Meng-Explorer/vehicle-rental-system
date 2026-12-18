package polymorphism;

import polymorphism.*;

public class Main {
    public static void main(String[] args) {
        Company myCompany = new Company("Tech Solutions", 3);

        myCompany.addDepartment("IT Department", 5);
        myCompany.addDepartment("HR Department", 3);

        // Instantiate using polymorphic subclasses
        Employee emp1 = new Hourly("E001", "Sokha", 40.00, 20.00);  // $800.00
        Employee emp2 = new Salary("E002", "Dara", 2500.00);        // $2,500.00
        Employee emp3 = new Hourly("E003", "Bopha", 35.00, 40.00);  // $1,400.00

        Department it = myCompany.getDepartment("IT Department");
        if (it != null) {
            it.add(emp1);
            it.add(emp2);
        }

        Department hr = myCompany.getDepartment("HR Department");
        if (hr != null) {
            hr.add(emp3);
        }

        myCompany.displayCompanyInfo();
    }
}
