package homework5;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EmployeeManager {
    private final List<Employee> employees;
    private final EmployeeStorage storage;

    public EmployeeManager(EmployeeStorage storage) {
        this.storage = storage;
        this.employees = new ArrayList<>(storage.loadEmployees());
    }

    public boolean exists(int id) {
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                return true;
            }
        }
        return false;
    }

    public Employee findById(int id) throws EmployeeNotFoundException {
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                return emp;
            }
        }
        throw new EmployeeNotFoundException("Employee not found.");
    }

    public boolean addEmployee(int id, String name, double salary) {
        if (exists(id)) {
            System.out.println("Error: An employee with ID " + id + " already exists.");
            return false;
        }
        try {
            Employee emp = new Employee(id, name, salary);
            employees.add(emp);
            storage.saveEmployees(employees);
            System.out.println("Employee added successfully.");
            return true;
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
            return false;
        }
    }

    public void viewAll() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        System.out.println("--- All Employees ---");
        System.out.printf("%-4s %-10s %s%n", "ID", "Name", "Salary");
        for (Employee emp : employees) {
            emp.printRow();
        }
    }

    public void updateEmployee(int id, String newName, double newSalary) throws EmployeeNotFoundException {
        Employee emp = findById(id);
        emp.setName(newName);
        emp.setSalary(newSalary);
        storage.saveEmployees(employees);
        System.out.println("Employee updated successfully.");
    }

    public void deleteEmployee(int id) throws EmployeeNotFoundException {
        Employee emp = findById(id);
        employees.remove(emp);
        storage.saveEmployees(employees);
        System.out.println("Employee deleted.");
    }

    public void showHighestAndLowest() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        double maxSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .max()
                .orElse(0.0);

        double minSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .min()
                .orElse(0.0);

        for (Employee emp : employees) {
            if (Double.compare(emp.getSalary(), maxSalary) == 0) {
                System.out.printf("Highest salary: %-4d %-10s $%.2f%n", emp.getId(), emp.getName(), emp.getSalary());
            }
        }

        for (Employee emp : employees) {
            if (Double.compare(emp.getSalary(), minSalary) == 0) {
                System.out.printf("Lowest salary:  %-4d %-10s $%.2f%n", emp.getId(), emp.getName(), emp.getSalary());
            }
        }
    }

    public void sortById() {
        employees.sort(Comparator.comparingInt(Employee::getId));
        storage.saveEmployees(employees);
        viewAll();
    }

    public void saveAll() {
        storage.saveEmployees(employees);
    }
}