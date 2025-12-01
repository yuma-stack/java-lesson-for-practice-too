/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lap1.after.midterm;
import java.util.HashMap;
import java.util.Map;
/**
 *
 * @author Administrator
 */
public class Lap1AfterMidterm {

    /**
     * @param args the command line arguments
     * 
     */
 class Employee {
    private String id;
    private String name;
    private String department;
    private double salary;

    public Employee(String id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getId() {
        return id;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name +
               ", Department: " + department + ", Salary: $" + salary;
    }
}

class EmployeeManager {
    private Map<String, Employee> employeeMap = new HashMap<>();

    public boolean addEmployee(String id, String name, String department, double salary) {
        if (employeeMap.containsKey(id)) {
            return false; // Employee ID already exists
        }
        Employee emp = new Employee(id, name, department, salary);
        employeeMap.put(id, emp);
        return true;
    }

    public Employee getEmployee(String id) {
        return employeeMap.get(id);
    }

    public boolean removeEmployee(String id) {
        return employeeMap.remove(id) != null;
    }

    public void viewAllEmployees() {
        if (employeeMap.isEmpty()) {
            System.out.println("No employee records available.");
        } else {
            for (Employee emp : employeeMap.values()) {
                System.out.println(emp);
            }
        }
    }
}

public class EmployeeManagerWithParams {
    public static void main(String[] args) {
        EmployeeManager manager = new EmployeeManager();

        // Adding employees using parameters
        manager.addEmployee("E001", "Alice", "HR", 50000);
        manager.addEmployee("E002", "Bob", "Finance", 60000);
        manager.addEmployee("E003", "Charlie", "IT", 70000);

        System.out.println("All Employees:");
        manager.viewAllEmployees();

        System.out.println("\nSearching for Employee ID E002:");
        Employee found = manager.getEmployee("E002");
        System.out.println(found != null ? found : "Employee not found.");

        System.out.println("\nRemoving Employee ID E003:");
        boolean removed = manager.removeEmployee("E003");
        System.out.println(removed ? "Employee removed." : "Employee not found.");

        System.out.println("\nUpdated Employee List:");
        manager.viewAllEmployees();
    }

}
}
        

