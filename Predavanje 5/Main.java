import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        try (BufferedReader br = new BufferedReader(new FileReader("EmployeeData.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String type = parts[0];
                String name = parts[1];
                int id = Integer.parseInt(parts[2]);
                double salary = Double.parseDouble(parts[3]);
                Date hireDay = dateFormat.parse(parts[4]);

                switch (type) {
                    case "EMPLOYEE":
                        employees.add(new Employee(name, id, salary, hireDay));
                        break;
                    case "MANAGER":
                        double bonus = Double.parseDouble(parts[5]);
                        employees.add(new Manager(name, id, salary, hireDay, bonus));
                        break;
                    case "INTERN":
                        int duration = Integer.parseInt(parts[5]);
                        employees.add(new Intern(name, id, salary, hireDay, duration));
                        break;
                }
            }
        } catch (IOException | ParseException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        // Display all employees
        for (Employee emp : employees) {
            System.out.println(emp.getDetails());
            emp.work();
            emp.raiseSalary(5); // Demonstration of raising salary

            // Cloning demonstration
            Employee clonedEmp = emp.clone();
            System.out.println("Cloned Employee: " + clonedEmp.getDetails());
            System.out.println();
        }
        // Zadatak 2 - sortiranje po plati
        Collections.sort(employees);
        System.out.println("Employees sorted by salary:");
        for (Employee emp : employees) {
            System.out.println(emp.getDetails());
        }

        // Zadatak 3 - godine radnog staza
        System.out.println("\nYears worked:");
        for (Employee emp : employees) {
            System.out.println(emp.getName() + ": " + emp.getYearsWorked() + " years");
        }

        // Zadatak 5 - pretraga zaposlenika
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nEnter employee name or ID: ");
        String search = scanner.nextLine();
        searchEmployee(employees, search);
        scanner.close();
    }

    public static void searchEmployee(ArrayList<Employee> employees, String search) {
        boolean found = false;
        for (Employee emp : employees) {
            if (emp.getName().equalsIgnoreCase(search) || String.valueOf(emp.getId()).equals(search)) {
                System.out.println(emp.getDetails());
                found = true;
            }
        }
        if (!found) {
            System.out.println("Employee not found.");
        }
    }
}
