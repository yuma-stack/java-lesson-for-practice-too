/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lap2;
import java.text.DecimalFormat;
import java.util.Scanner;

/**
 *
 * @author Administrator
 */
public class Lap2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Prompt user for input
        try ( // TODO code application logic here
                Scanner scanner = new Scanner(System.in)) {
            // Prompt user for input
            System.out.println("Enter employee details:");
            
            System.out.print("Enter ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();  // consume the newline
            
            System.out.print("Enter first name: ");
            String firstName = scanner.nextLine();
            
            System.out.print("Enter last name: ");
            String lastName = scanner.nextLine();
            
            System.out.print("Enter gender (M/F): ");
            char gender = scanner.next().charAt(0);
            scanner.nextLine();  // consume the newline
            
            System.out.print("Enter address: ");
            String address = scanner.nextLine();
            
            System.out.print("Enter date of birth (YYYY-MM-DD): ");
            String dob = scanner.nextLine();
            
            System.out.print("Subject: ");
            String subject = scanner.nextLine();
            
            System.out.print("Enter salary: ");
            double salary = scanner.nextDouble();
            scanner.nextLine();  // consume the newline
            
            System.out.print("Enter position: ");
            String position = scanner.nextLine();
            
            DecimalFormat df=new DecimalFormat("#,##0.00");
            
            // Display employee details with formatted output
            System.out.println("\nEmployee Details:");
            System.out.println("-----------------------------------------------------------------------------------------------------");
            System.out.println(String.format("| %-3s | %-20s | %-6s | %-15s | %-12s | %-8s | %-15s",
                    "Id", "Full Name", "Gender", "Address", "Date of Birth", "Salary", "Position"));
            System.out.println("----------------------------------------------------------------------------------------------------");
            System.out.println(String.format("| %-3d | %-20s | %-6s | %-15s | %-13s | %-8.2f | %-15s",
                    id, firstName + " " + lastName, gender, address, dob, salary, position));
            System.out.println("-----------------------------------------------------------------------------------------------------");
//
System.out.println("\t\t\t\t\t\t\t\t\t\tSubject   : " + subject);
System.out.println("\t\t\t\t\t\t\t\t\t\tSalary    : $ " + String.format("%.2f", salary));
System.out.println("\t\t\t\t\t\t\t\t\t\tPosition  : " + position);
        }
    }
    
}
    
    

