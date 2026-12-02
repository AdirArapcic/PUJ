import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("EmployeeData.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String type = parts[0];
                String name = parts[1];
                int id = Integer.parseInt(parts[2]);
                double salary = Double.parseDouble(parts[3]);

                if (type.equals("EMPLOYEE")) {
                    employees.add(new Employee(name, id, salary));
                } else if (type.equals("MANAGER")) {
                    double bonus = Double.parseDouble(parts[4]);
                    employees.add(new Manager(name, id, salary, bonus));
                // 1. Dodavanje pripravnika
                } else if (type.equals("INTERN")) {
                    String school = parts[4];
                    employees.add(new Intern(name, id, salary, school));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        // Display all employees and managers
        for (Employee emp : employees) {
            System.out.println(emp.getDetails());
            emp.work();
        }
        // 2. Ukupni troskovi plata
        System.out.println("\nTotal salary: $" + calculateTotalSalary(employees));

        // 3. Sortiranje po plati
        sortEmployees(employees);
        System.out.println("\nSorted employees:");
        for (Employee emp : employees) {
            System.out.println(emp.getDetails());
        }

        // 4. Spremanje u datoteku
        saveEmployees(employees);

        // 5. Zaposlenik mjeseca
        employeeOfTheMonth(employees);
    }

    public static double calculateTotalSalary(ArrayList<Employee> employees) {
        double total = 0;
        for (Employee emp : employees) {
            if (emp instanceof Manager) {
                Manager manager = (Manager) emp;
                total += manager.getTotalSalary();
            } else {
                total += emp.getSalary();
            }
        }
        return total;
    }

    public static void sortEmployees(ArrayList<Employee> employees) {
        for (int i = 0; i < employees.size() - 1; i++) {
            for (int j = i + 1; j < employees.size(); j++) {
                if (employees.get(i).getSalary() < employees.get(j).getSalary()) {
                    Employee temp = employees.get(i);
                    employees.set(i, employees.get(j));
                    employees.set(j, temp);
                }
            }
        }
    }

    public static void saveEmployees(ArrayList<Employee> employees) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("EmployeeData.txt"))) {
            for (Employee emp : employees) {
                String data = emp.getName() + "," + emp.getId() + "," + emp.getSalary();
                if (emp instanceof Manager) {
                    Manager manager = (Manager) emp;
                    bw.write("MANAGER," + data + "," + manager.getBonus());
                } else if (emp instanceof Intern) {
                    Intern intern = (Intern) emp;
                    bw.write("INTERN," + data + "," + intern.getSchool());
                } else {
                    bw.write("EMPLOYEE," + data);
                }
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    public static void employeeOfTheMonth(ArrayList<Employee> employees) {
        Employee bestEmployee = null;
        double maxSalary = 0;

        for (Employee emp : employees) {
            double salary = emp.getSalary();
            if (emp instanceof Manager) {
                Manager manager = (Manager) emp;
                salary = manager.getTotalSalary();
            }
            if (bestEmployee == null || salary > maxSalary) {
                maxSalary = salary;
                bestEmployee = emp;
            }
        }
        if (bestEmployee != null) {
            System.out.println("\nEmployee of the month:");
            System.out.println(bestEmployee.getDetails());
            System.out.println("Total salary: $" + maxSalary);
        }
    }
}
