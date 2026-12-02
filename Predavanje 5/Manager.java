import java.util.Date;

public class Manager extends Employee {
    private double bonus;

    public Manager(String name, int id, double salary, Date hireDay, double bonus) {
        super(name, id, salary, hireDay);
        this.bonus = bonus;
    }

    @Override
    public void work() {
        System.out.println(getName() + " is managing the team.");
    }

    public double getTotalSalary() {
        return getSalary() + bonus;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + ", Bonus: $" + bonus + ", Total Salary: $" + getTotalSalary();
    }

    @Override
    public void raiseSalary(double percent) {
        super.raiseSalary(percent);
        bonus = bonus + bonus * percent / 100;
        System.out.println(getName() + "'s bonus increased proportionally, new bonus is $" + bonus);
    }

    @Override
    public Manager clone() {
        return (Manager) super.clone();
    }
}
