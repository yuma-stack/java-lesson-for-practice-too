/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication1;

import java.util.Scanner;

/**
 *
 * @author Administrator
 */
public class JavaApplication1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Prompt user for input
        try ( // TODO code application logic here
        //System.out.println("hello world");
        //System.out.println("My name is yuma");
                Scanner scanner = new Scanner(System.in)) {
            // Prompt user for input
            System.out.println("Enter Teacher Details:");
            
            System.out.print("Enter Id: ");
            int id = scanner.nextInt();
//            scanner.nextLine();  // consume the newline
            
            System.out.print("Enter First Name: ");
            String FirstName = scanner.nextLine();
            
            System.out.print("Enter Last Name: ");
            String LastName = scanner.nextLine();
            
            System.out.print("Enter Gender (M/F): ");
            char gender = scanner.next().charAt(0);
            scanner.nextLine();  // consume the newline
            
            System.out.print("Enter Address: ");
            String address = scanner.nextLine();
            
            System.out.print("Enter Date of birth (YYYY-MM-DD): ");
            String dob = scanner.nextLine();
            
            System.out.print("Enter Salary: ");
            double Salary = scanner.nextDouble();
            scanner.nextLine();  // consume the newline
            
            System.out.print("Enter Position: ");
            String Position = scanner.nextLine();
            
            System.out.print("Enter Subject: ");
            String Subject = scanner.nextLine();
            
            // Display teacher details with formatted output
            System.out.println("\nTeacher Details:");
            System.out.println("-------------------------------------------------------------------------------------------------------");
            System.out.println(String.format("| %-3s | %-20s | %-6s | %-15s | %-13s | %-8s | %-6s | %-7s",
                    "Id", "Full Name", "Gender", "Address", "Date of Birth", "Salary", "Position", "Subject"));
            System.out.println("------------------------------------------------------------------------------------------");
            System.out.println(String.format("| %-3d | %-20s | %-6s | %-15s | %-13s | %-8s | %-8s | %-6s",
                    id, FirstName + " " + LastName, gender, address, dob, Salary, Position, Subject));
            System.out.println("-------------------------------------------------------------------------------------------------------");
        }
    }
    }
    

