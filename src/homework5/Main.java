package homework5;

import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "employees.txt";
    private static final String VALID_USERNAME = "dara";
    private static final String VALID_PASSWORD = "123";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeStorage storage = new EmployeeStorage(FILE_NAME);
        EmployeeManager manager = new EmployeeManager(storage);

        login(scanner);
        runMenuLoop(scanner, manager);

        scanner.close();
    }

    private static void login(Scanner scanner) {
        System.out.println("Login");
        while (true) {
            System.out.print("Enter username: ");
            String username = scanner.nextLine();

            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            if (VALID_USERNAME.equals(username) && VALID_PASSWORD.equals(password)) {
                System.out.println("Welcome to Employee Management Software");
                System.out.println();
                return;
            } else {
                System.out.println("Your info is not correct, please input again.");
            }
        }
    }

    private static void runMenuLoop(Scanner scanner, EmployeeManager manager) {
        while (true) {
            showMenu();
            int choice = readMenuChoice(scanner);

            switch (choice) {
                case 1:
                    handleAdd(scanner, manager);
                    break;
                case 2:
                    manager.viewAll();
                    break;
                case 3:
                    handleUpdate(scanner, manager);
                    break;
                case 4:
                    handleDelete(scanner, manager);
                    break;
                case 5:
                    manager.showHighestAndLowest();
                    break;
                case 6:
                    manager.sortById();
                    break;
                case 0:
                    manager.saveAll();
                    System.out.println("Data saved. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Please enter a number between 0 and 6.");
                    break;
            }
            System.out.println();
        }
    }

    private static void showMenu() {
        System.out.println("Main Menu");
        System.out.println("1) Add a new employee");
        System.out.println("2) View all the employees");
        System.out.println("3) Update employee");
        System.out.println("4) Delete employee");
        System.out.println("5) Find the highest salaries and lowest salaries");
        System.out.println("6) Sort employees by id");
        System.out.println("0) Exit Program");
    }

    private static int readMenuChoice(Scanner scanner) {
        while (true) {
            System.out.print("Please select an option(0-6) : ");
            String input = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(input);
                if (choice < 0 || choice > 6) {
                    System.out.println("Invalid choice. Please select an option between 0 and 6.");
                    showMenu();
                } else {
                    return choice;
                }
            } catch (NumberFormatException ex) {
                System.out.println("Invalid input. Please enter a number between 0 and 6.");
                showMenu();
            }
        }
    }

    private static void handleAdd(Scanner scanner, EmployeeManager manager) {
        while (true) {
            int id;
            while (true) {
                id = readPositiveInt(scanner, "Enter Employee ID: ");
                if (manager.exists(id)) {
                    System.out.println("Error: Employee ID " + id + " already exists. Please enter another ID.");
                } else {
                    break;
                }
            }

            String name = readValidName(scanner, "Enter Employee Name: ");
            double salary = readNonNegativeDouble(scanner, "Enter Employee Salary: ");

            manager.addEmployee(id, name, salary);

            String again;
            while (true) {
                System.out.print("Do you want to input another (Y/N): ");
                again = scanner.nextLine().trim().toUpperCase();
                if (again.equals("Y") || again.equals("N")) {
                    break;
                }
                System.out.println("Please enter Y or N.");
            }

            if (again.equals("N")) {
                break;
            }
        }
    }

    private static void handleUpdate(Scanner scanner, EmployeeManager manager) {
        int id = readInt(scanner, "Enter Employee ID to update: ");
        if (!manager.exists(id)) {
            System.out.println("Employee not found.");
            return;
        }

        String name = readValidName(scanner, "Enter new Employee Name: ");
        double salary = readNonNegativeDouble(scanner, "Enter new Employee Salary: ");

        try {
            manager.updateEmployee(id, name, salary);
        } catch (EmployeeNotFoundException | IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private static void handleDelete(Scanner scanner, EmployeeManager manager) {
        int id = readInt(scanner, "Enter Employee ID to delete: ");
        if (!manager.exists(id)) {
            System.out.println("Employee not found.");
            return;
        }

        while (true) {
            System.out.print("Are you sure (Y/N): ");
            String confirm = scanner.nextLine().trim().toUpperCase();
            if (confirm.equals("Y")) {
                try {
                    manager.deleteEmployee(id);
                } catch (EmployeeNotFoundException ex) {
                    System.out.println(ex.getMessage());
                }
                break;
            } else if (confirm.equals("N")) {
                System.out.println("Deletion cancelled.");
                break;
            } else {
                System.out.println("Please enter Y or N.");
            }
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                System.out.println("Invalid number. Please enter an integer.");
            }
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("ID must be a positive number.");
        }
    }

    private static double readNonNegativeDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (value >= 0) {
                    return value;
                }
                System.out.println("Salary cannot be negative.");
            } catch (NumberFormatException ex) {
                System.out.println("Invalid salary. Please enter a numeric value.");
            }
        }
    }

    private static String readValidName(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty.");
            } else if (name.contains(",")) {
                System.out.println("Name cannot contain commas.");
            } else {
                return name;
            }
        }
    }
}
