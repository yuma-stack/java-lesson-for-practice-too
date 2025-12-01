/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaswitchstatement;

/**
 *
 * @author Administrator
 */
public class Javaswitchstatement {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        /*int day=1;
        switch (day){
            case 1:System.out.println("Monday");
            break;
            case 2:
                System.out.println("Tuesday");
            break;
            case 3:
                System.out.println("Wednesday");
            break;
            case 4:
                System.out.println("Thursday");
            break;
            case 5:
                System.out.println("Firday");
            break;
            case 6:
                System.out.println("Saturday");
            break;
            case 7:
                System.out.println("Sonday");
            //break;
            default:System.out.println("Invalid day");
        }*/
        for (int i = 0;i < 5; i++){
            if(i == 2){
                continue;
            }
            System.out.print(i+""); 
        }
        
    }
    
}
