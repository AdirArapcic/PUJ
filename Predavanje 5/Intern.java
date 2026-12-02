import java.util.Date;

public class Intern extends Employee {
    private int durationInMonths; // Duration of the internship in months

    public Intern(String name, int id, double salary, Date hireDay, int durationInMonths) {
        super(name, id, salary, hireDay);
        this.durationInMonths = durationInMonths;
    }

    public int getDurationInMonths() {
        return durationInMonths;
    }

    public void setDurationInMonths(int durationInMonths) {
        this.durationInMonths = durationInMonths;
    }

    @Override
    public void work() {
        System.out.println(getName() + " is working as an intern for " + durationInMonths + " months.");
    }

    @Override
    public String getDetails() {
        return super.getDetails() + ", Internship Duration: " + durationInMonths + " months";
    }

    @Override
    public Intern clone() {
        return (Intern) super.clone(); // Reuses Employee's clone method for deep copy
    }
}