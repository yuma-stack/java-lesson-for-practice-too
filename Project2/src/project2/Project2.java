/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package project2;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 *
 * @author Administrator
 */
public class Project2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int id;
        String lastName, firstName, gender, address, position, subject;
        LocalDate dob;
        double salary;

        Scanner cin = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#,##0.00");
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        System.out.print("Input ID: ");
        id = Integer.parseInt(cin.nextLine());

        System.out.print("Input Your First Name: ");
        firstName = cin.nextLine();

        System.out.print("Input Your Last Name: ");
        lastName = cin.nextLine();

        System.out.print("Input Your Gender: ");
        gender = cin.nextLine();

        System.out.print("Input Your Address: ");
        address = cin.nextLine();

        // Input and validate date of birth
        while (true) {
            System.out.print("Input Your Date Of Birth (yyyy-MM-dd): ");
            String dobInput = cin.nextLine();
            try {
                dob = LocalDate.parse(dobInput, dateFormatter);
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please enter in yyyy-MM-dd format.");
            }
        }

        System.out.print("Input Your Salary: ");
        salary = Double.parseDouble(cin.nextLine());

        System.out.print("Input Your Position: ");
        position = cin.nextLine();

        System.out.print("Input Your Subject: ");
        subject = cin.nextLine();
        
        System.out.println("-----------------------------------------------------------------------------------------------------------------");
        System.out.printf(" %-10s %-20s %-15s %-15s %-20s %n", "Id", "Full Name", "Gender", "Address", "Date Of Birth");
        System.out.println("-----------------------------------------------------------------------------------------------------------------");
        System.out.printf(" %-10d %-20s %-15s %-15s %-20s %n", id, firstName + " " + lastName, gender, address, dob.format(dateFormatter));
        System.out.println("-----------------------------------------------------------------------------------------------------------------");
        System.out.printf(" %-10s %-20s %-15s %-15s %-10s %s $%s %n", "", "", "", "", "Salary", ":", df.format(salary));
        System.out.printf(" %-10s %-20s %-15s %-15s %-10s %s %s %n", "", "", "", "", "Subject", ":", subject);
        System.out.printf(" %-10s %-20s %-15s %-15s %-10s %s %s %n", "", "", "", "", "Position", ":", position);
        System.out.println("-----------------------------------------------------------------------------------------------------------------");
        
        // TODO code application logic here
    }
    
}
