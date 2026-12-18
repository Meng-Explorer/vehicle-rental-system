package polymorphism;
public class Employee {
    private String id;
    private String name;

    public Employee() {
        this.id = "";
        this.name = "Unknown";
    }

    public Employee(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public double pay() {
        return 0.0;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
}