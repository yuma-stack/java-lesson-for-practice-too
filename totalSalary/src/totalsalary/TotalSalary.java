package totalsalary;
import java.util.Scanner;
import java.time.LocalDate;


public class TotalSalary {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.println("------------------");
        
        // Variable declarations
        int id;
        String firstName, lastName, gender, address, position,fullName;
        LocalDate dateOfBirth; 
        double totalTime, extraTime1 = 0, extraTime2 = 0, bonusSalary = 0, basicSalary=100, totalSalary,
         bonusRate1 = 1.25,bonusRate2 = 1.5, lostRate = 0.50, lostSalary = 0;
  
            // 150% rate for second tier overtime (not 200% as commented)        double totalTime, extraTime1 = 0, extraTime2 = 0, bonusSalary = 0, basicSalary, totalSalary,

        
        
        // Input collection
        System.out.print("Input ID: ");
        id = Integer.parseInt(cin.nextLine());
        
        System.out.print("Input LastName: ");
        lastName = cin.nextLine();
        
        System.out.print("Input FirstName: ");
        firstName = cin.nextLine();
        
        System.out.print("Input Gender (M/F): ");
        gender = cin.nextLine();
        
        System.out.print("Input Address: ");
        address = cin.nextLine();
        
        System.out.print("Input Position: ");
        position = cin.nextLine();
        
        System.out.print("Date Of Birth (YYYY-MM-DD): ");
        dateOfBirth = LocalDate.parse(cin.nextLine());
        
        System.out.print("Input Total Working Hours: ");
        totalTime = Double.parseDouble(cin.nextLine());
        
     
        
        fullName = firstName +" "+lastName;
        
        System.out.println("-------------------------------------------------------------------------------------------------------");   
        System.out.format("%s %10s %25s %20s %15s %20s","id","Full Name","Gender","Address","DateOfbirth","Position");
        System.out.println("\n-----------------------------------------------------------------------------------------------------");
        System.out.format("%s %12s %19s %20s %19s %16s ",id,fullName,gender,address,dateOfBirth,position);
        System.out.println("\n-----------------------------------------------------------------------------------------------------");
        // Salary calculation logic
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
        
        // Output results
        System.out.println("\nEmployee Salary Details:");
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Position: " + position);
        System.out.println("Basic Salary: $" + String.format("%.2f", basicSalary));
        System.out.println("Total Hours Worked: " + totalTime);
        System.out.println("Extra Time 1 (100-120 hrs): " + extraTime1 + " hours");
        System.out.println("Extra Time 2 (>120 hrs): " + extraTime2 + " hours");
        System.out.println("Bonus Rate 1: " + (bonusRate1 * 100) + " $/h");
        System.out.println("Bonus Rate 2: " + (bonusRate2 * 100) + " $/h");
        System.out.println("Bonus Salary: $" + String.format("%.2f", bonusSalary));
        //System.out.println("TotalTime: " + (totalWorkinghours + basicSalary));
        if (lostSalary > 0) {
            System.out.println("Lost Salary: $" + String.format("%.2f", lostSalary));
        }
        System.out.println("Total Salary: $" + String.format("%.2f", totalSalary));
        
         
      
    }
}