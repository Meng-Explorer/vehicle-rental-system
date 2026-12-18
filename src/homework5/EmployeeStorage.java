package homework5;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeStorage {
    private final String fileName;

    public EmployeeStorage(String fileName) {
        this.fileName = fileName;
    }

    public List<Employee> loadEmployees() throws NumberFormatException, IllegalArgumentException {
        List<Employee> employees = new ArrayList<>();
        File file = new File(fileName);

        if (!file.exists()) {
            return employees;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length != 3) {
                    System.out.println("Warning: Skipping broken line " + lineNumber + " in " + fileName);
                    continue;
                }

                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                double salary = Double.parseDouble(parts[2].trim());

                Employee emp = new Employee(id, name, salary);
                boolean duplicate = employees.stream().anyMatch(e -> e.getId() == id);
                if (duplicate) {
                    System.out.println("Warning: Skipping duplicate ID " + id + " on line " + lineNumber);
                    continue;
                }
                employees.add(emp);
            }
        } catch (IOException ex) {
            System.out.println("Error reading file " + fileName + ": " + ex.getMessage());
        }

        return employees;
    }

    public void saveEmployees(List<Employee> employees) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Employee emp : employees) {
                writer.write(emp.toCsvLine());
                writer.newLine();
            }
        } catch (IOException ex) {
            System.out.println("Error saving file " + fileName + ": " + ex.getMessage());
        }
    }
}
