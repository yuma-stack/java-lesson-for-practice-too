/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package test.result;

/**
 *
 * @author Administrator
 */
public class TestResult {
        public static int calculate(int a, int b){
                if (b == 0){
                    return 0;
                    
                }
                else{
                 return calculate(b, a%b);
            }
        }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       int result = calculate (12,18);
        System.out.println(result);
        
   
        
    
}
}
