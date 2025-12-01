/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package student;
import java.util.Scanner;
import java.time.LocalDate;
/**
 *
 * @author Administrator
 */
public class Student {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner cin=new Scanner(System.in);
        System.out.println("------------------Student ManagermentSystem----------------------------");
        int id;
        String firstName,lastName,gender,address,position,fullName;
        double totalTime,totalSalary;
        LocalDate dateOfbirth;
        double extraTime1,extraTime2,bonusRate1=1.25,bonusRate2=1.50,bonusSalary,basicSalary=100,
        lostSalary,lostRate = 0.50;
        
        System.out.print("Input ID :");
        id=Integer.valueOf(cin.nextLine());
        System.out.print("Input your FirstName :");
        firstName = cin.nextLine();
        System.out.print("Input your LastName :");
        lastName = cin.nextLine();
        System.out.print("Input your Gender :");
        gender = cin.nextLine();
        System.out.print("Input your DateOfBirth :");
        dateOfbirth = LocalDate.parse(cin.nextLine());
        System.out.print("Input your Position :");
        position = cin.nextLine();
        System.out.print("Input your Address :");
        address = cin.nextLine();
        System.out.print("Input TotalTime :");
        totalTime = Double.parseDouble(cin.nextLine());
        
        //output employee information 
        
        fullName = firstName + " " +lastName;
        
        
        System.out.println("---------------------------------------------------------------------------------------------------------------------------");
        System.out.format("%s %10s %20 %25a %25s %23a %16s %25a","ID","FullName","Gender","DateOfbirth","Postion","Address","TotalTime","TotalSalary");
        System.out.println("");
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------");
        System.out.format("%s %10 %20 %25a %25s %23a %16s %25a",id,fullName,gender,dateOfbirth,position,address,totalTime);
        
        //take codition to all variable
        if (totalTime < 100) {
            totalSalary = basicSalary;
            lostSalary = (100 - totalTime) * (basicSalary/100) * lostRate;
            totalSalary = basicSalary - lostSalary;
            extraTime1 = 0;
            extraTime2 = 0;
            bonusSalary = 0;
        } else if (totalTime <= 100) {
            totalSalary = basicSalary;
            extraTime1 = 0;
            extraTime2 = 0;
            bonusSalary = 0;
        } else if (totalTime <= 120) {
            extraTime1 = totalTime - 100;
            extraTime2 = 0;
            bonusSalary = extraTime1 * (basicSalary/100) * bonusRate1;
            totalSalary = basicSalary + bonusSalary;
        } else {
            extraTime1 = 20;  // Max first tier overtime
            extraTime2 = totalTime - 120;
            bonusSalary = (extraTime1 * (basicSalary/100) * bonusRate1) + 
                         (extraTime2 * (basicSalary/100) * bonusRate2);
            totalSalary = basicSalary + bonusSalary;
        }
               
        
    }
    
}
