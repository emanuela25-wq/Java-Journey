// File: EmployeeDatabase.java
import java.util.Scanner;
import java.util.ArrayList;

public class FamilayCompany {
    
    static class Employee {
        String name;
        int birthYear;
        int birthMonth;
        int birthDay;
        int age;
        double basicSalary;
        int dayWorks;
        double bonus;
        double takeHomePay;
        
        Employee(String name, int birthYear, int birthMonth, int birthDay, 
                 double basicSalary, int dayWorks) {
            this.name = name;
            this.birthYear = birthYear;
            this.birthMonth = birthMonth;
            this.birthDay = birthDay;
            this.basicSalary = basicSalary;
            this.dayWorks = dayWorks;
        }
        
        void calculateAge(int currentYear, int currentMonth, int currentDay) {
            age = currentYear - birthYear;
            if (currentMonth < birthMonth || 
                (currentMonth == birthMonth && currentDay < birthDay)) {
                age--;
            }
        }
        
        void calculatePay() {
            if (dayWorks > 20) {
                bonus = 100000;
            } else if (dayWorks < 20) {
                bonus = 35000;
            } else {
                bonus = 0;
            }
            takeHomePay = (basicSalary / 30) * dayWorks + bonus;
        }
        
        void displayInfo() {
            System.out.println("\n--- EMPLOYEE DETAILS ---");
            System.out.println("Name           : " + name);
            System.out.println("Age            : " + age);
            System.out.println("Raw Salary     : Rp " + (int)basicSalary);
            System.out.println("Days Worked    : " + dayWorks);
            System.out.println("Bonus          : Rp " + (int)bonus);
            System.out.println("Take Home Pay  : Rp " + (int)takeHomePay);
            System.out.println("------------------------");
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Current date: March 2026
        int currentYear = 2026;
        int currentMonth = 3;
        int currentDay = 8;
        
        // ArrayList of employees
        ArrayList<Employee> employees = new ArrayList<>();
        
        // Add all employees
        employees.add(new Employee("Geca", 2007, 8, 15, 8500000, 25));
        employees.add(new Employee("Kayla", 2007, 2, 15, 9200000, 15));
        employees.add(new Employee("Allen", 2007, 3, 15, 8800000, 22));
        employees.add(new Employee("Nayla", 2006, 8, 15, 9500000, 18));
        employees.add(new Employee("Angelina", 2007, 8, 6, 8900000, 20));
        employees.add(new Employee("Leviya", 2007, 7, 15, 8700000, 24));
        employees.add(new Employee("Divya", 2007, 3, 15, 9100000, 16));
        employees.add(new Employee("Vitra", 2007, 6, 15, 8600000, 21));
        employees.add(new Employee("Kezia", 2006, 10, 15, 9400000, 19));
        
        // Calculate for everyone first
        for (Employee emp : employees) {
            emp.calculateAge(currentYear, currentMonth, currentDay);
            emp.calculatePay();
        }
        
        // Welcome message
        System.out.println("=================================");
        System.out.println("WELCOME TO FAMILAY'S COMPANY DATABASE");
        System.out.println("=================================");
        
        // Display employee list
        System.out.println("\nCurrent Employees:");
        for (int i = 0; i < employees.size(); i++) {
            System.out.println((i+1) + ". " + employees.get(i).name);
        }
        
        // Search loop
        boolean keepSearching = true;
        
        while (keepSearching) {
            System.out.println("\n---------------------------------");
            System.out.print("Enter employee name to see Salary! (or 'exit' to quit): ");
            String searchName = scanner.nextLine();
            
            if (searchName.equalsIgnoreCase("exit")) {
                keepSearching = false;
                break;
            }
            
            boolean found = false;
            for (Employee emp : employees) {
                if (emp.name.equalsIgnoreCase(searchName)) {
                    emp.displayInfo();
                    found = true;
                    break;
                }
            }
            
            if (!found) {
                System.out.println("Employee '" + searchName + "' not found!");
            }
        }
        
        // Goodbye message
        System.out.println("\n=================================");
        System.out.println("THANK YOU FOR USING THE DATABASE");
        System.out.println("=================================");
        
        scanner.close();
    }
}