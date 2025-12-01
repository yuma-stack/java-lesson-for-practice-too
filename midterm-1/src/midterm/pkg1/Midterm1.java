/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package midterm.pkg1;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.time.DayOfWeek;


/**
 *
 * @author Administrator
 */
public class Midterm1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner cin = new Scanner(System.in);
        System.out.println("------------------------------------------    Loan Money  ------------------------------------------");
        double loanMoney, loanRate = 1.5;
        int termLoan = 12;
        LocalDate borrowDate, dateOfPayment;
        DecimalFormat df = new DecimalFormat("#,##0.00");
        double principal, balance, interest = 0, payment = 0;
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("y-MM-dd");
        DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("y-MM-dd EEEE");

        System.out.print("Input Loan Money  : ");
        loanMoney = Double.parseDouble(cin.nextLine());
        System.out.print("Input Loan Rate   : ");
        loanRate = Double.parseDouble(cin.nextLine());
        System.out.print("Input Month       : ");
        termLoan = Integer.parseInt(cin.nextLine());
        System.out.print("Input Borrow Date : ");
        borrowDate = LocalDate.parse(cin.nextLine());
        System.out.println("");

        principal = loanMoney / termLoan;

        System.out.println("-------------------------------------- Schedule Payment --------------------------------------------");
        System.out.print(String.format("%50s %3s %s", "Loan Money", ": ", df.format(loanMoney)));
        System.out.print(String.format("%19s %2s %s", "Loan Rate", ": ", df.format(loanRate)));
        System.out.println("");
        System.out.print(String.format("%51s %2s %s", "Borrow Date", ": ", dtf.format(borrowDate)));
        System.out.print(String.format("%17s %2s %s", "Month", ": ", termLoan + " Months"));
        System.out.println("");

        System.out.println("----------------------------------------------------------------------------------------------------");
        System.out.println(String.format("%-2s %23s %15s %15s %15s %15s",
                "N", "Date of Payment", "Payment", "Interest", "Principal", "Balance"));
        System.out.println("----------------------------------------------------------------------------------------------------");
        for (int i = 1; i <= termLoan; i++) {
            dateOfPayment = borrowDate.plusMonths(i);
            // Check if payment date falls on Saturday or Sunday
            if (dateOfPayment.getDayOfWeek() == DayOfWeek.SATURDAY) {
                dateOfPayment = dateOfPayment.plusDays(2);
                interest = (loanMoney * loanRate) / 100 /30 * 32;
                payment = principal + interest;
            } else if (dateOfPayment.getDayOfWeek() == DayOfWeek.SUNDAY) {
                dateOfPayment = dateOfPayment.plusDays(1);
                interest = (loanMoney * loanRate) / 100 /30 * 31;
                payment = principal + interest;
            } else if (dateOfPayment == dateOfPayment) {
                interest = (loanMoney * loanRate) / 100;
                payment = principal + interest;
            }
            
            
//            interest = (loanMoney * loanRate) / 100;
//            payment = principal + interest;
            balance = loanMoney - principal;
            loanMoney = balance;
            System.out.println(String.format("%-8s %-25s %-15s %-15s %-16s %s",
                    i, dtf1.format(dateOfPayment), df.format(payment), df.format(interest), df.format(principal), df.format(balance)));
            System.out.println("----------------------------------------------------------------------------------------------------");
        }
    }
    
}
