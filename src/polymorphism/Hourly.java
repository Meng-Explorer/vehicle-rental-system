package polymorphism;
public class Hourly extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public Hourly() {
        super();
        this.hourlyRate = 0.0;
        this.hoursWorked = 0.0;
    }

    public Hourly(String id, String name, double hourlyRate, double hoursWorked) {
        super(id, name);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(double hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double pay() {
        return hourlyRate * hoursWorked;
    }
}
