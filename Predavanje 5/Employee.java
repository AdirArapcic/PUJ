import java.util.Date;
import java.util.Calendar;

public class Employee implements CloneableEmployee, Comparable<Employee> {
    private String name;
    private int id;
    private double salary;
    private Date hireDay;

    public Employee(String name, int id, double salary, Date hireDay) {
        this.name = name;
        this.id = id;
        this.salary = salary;
        this.hireDay = hireDay;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getSalary() {
        return salary;
    }

    public Date getHireDay() {
        return hireDay;
    }

    public void work() {
        System.out.println(name + " is working.");
    }

    public String getDetails() {
        return "ID: " + id + ", Name: " + name + ", Salary: $" + salary + ", Hire Day: " + hireDay;
    }

    public void raiseSalary(double percent) {
        salary = salary + salary * percent / 100;
        System.out.println(name + "'s salary increased by " + percent + "% to $" + salary);
    }

    // Zadatak 2 - sortiranje po plati
    @Override
    public int compareTo(Employee other) {
        if (salary < other.getSalary()) {
            return -1;
        } else if (salary > other.getSalary()) {
            return 1;
        }
        return 0;
    }

    // Zadatak 3 - godine radnog staza
    public int getYearsWorked() {
        Calendar start = Calendar.getInstance();
        start.setTime(hireDay);
        Calendar today = Calendar.getInstance();

        int years = today.get(Calendar.YEAR) - start.get(Calendar.YEAR);
        start.add(Calendar.YEAR, years);

        if (today.before(start)) {
            years--;
        }
        if (years < 0) {
            years = 0;
        }
        return years;
    }

    // Zadatak 4 - duboko kopiranje datuma
    @Override
    public Employee clone() {
        try {
            Employee copy = (Employee) super.clone();
            copy.hireDay = (Date) hireDay.clone();
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
