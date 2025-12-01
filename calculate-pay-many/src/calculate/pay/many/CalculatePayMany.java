/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculate.pay.many;

import java.util.Scanner;
import java.time.LocalDate;
import java.text.DecimalFormat;

/**
 *
 * @author Administrator
 */
public class CalculatePayMany {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //while loop in javaprograming
        /* int i = 1;
        while(i <= 15){
            System.out.println("i="+i);
            i++;
        }
        //for loop in javaprograming
        
        for(i=0; i<+5; i++){
            System.out.println("i love soy!!!" +i);
        }
        for( i=0; i<=10; i++){
            System.out.println("i= "+i);
        }
        
        // do & while loop in javagraming
        
       do{
           System.out.println("" +i);
       }while (i<=10);*/

        Scanner cin = new Scanner(System.in);

        System.out.println("-------------------------");

        double loanMoney ;
        double loanRate ;
        int termLoan ;
        LocalDate borrowDate,dateOfPayment;
        DecimalFormat df = new DecimalFormat("#,##0.00");
        System.out.print("Input Loan Money:$ ");
        loanMoney = Double.valueOf(cin.nextLine());
        System.out.print("Input Loan Rate:$ ");
        loanRate = Double.valueOf(cin.nextLine());
        System.out.print("Input Month: ");
        termLoan=Integer.valueOf(cin.nextLine());
        System.out.print("Input Borrrow Date: ");
        borrowDate = LocalDate.parse("2025-03-21");
        System.out.println("");
        double Principal;
        double Interest,Balance,Payment;
        Principal= loanMoney /termLoan;
            Interest = (loanMoney * loanRate)/100;
            Payment = Interest + Principal;
            Balance = loanMoney - Principal;
        
        

        System.out.println("----------Schedule payment----------------------------------------");

        System.out.print(String.format("%49s %2s %s", "Loan Money", ":", df.format(loanMoney)));
        System.out.print(String.format("%20s %2s %s", "Loan Rate", ":", df.format(loanRate)+"%"));
        System.out.println("");

        System.out.print(String.format("%50s %2s %s", "Borrow Date", ":", borrowDate));
        System.out.print(String.format("%12s %2s %s", "Month", ":", termLoan + " Month"));
        System.out.println("");
        System.out.println("--------------------------------------------------------------");
        String columnHeader = String.format("%s %20s %15s %15s %15s %15s",//columnHeader
                "N", "Date Of payment", "Payment", "Interest", "Principal", "Balance");
        System.out.println(columnHeader);//columnHeader
        System.out.println("---------------------------------------------------------------------------------------------");
        for (int i = 1; i <= termLoan; i++) {
            dateOfPayment=borrowDate.plusMonths(i);
            Interest = (loanMoney * loanRate)/100;
            Payment = Interest + Principal;
            Balance = loanMoney - Principal;
            loanMoney = Balance;
            String row = String.format("%s %20s %15s %15s %15s %15s",//
                    i, dateOfPayment, df.format(Payment),df.format(Interest),df.format(Principal) ,df.format(Balance));
            System.out.println(row);
            System.out.println("-----------------------------------------------------------------------------------------");
        }
    }

}
