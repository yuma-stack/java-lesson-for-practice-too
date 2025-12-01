/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test.result;

/**
 *
 * @author Administrator
 */
public class RecursiveSum {
     static int sumEvenNumbers(int n){
            if (n <= 0){
                return 0;
            }
            if(n % 2 == 0){
                return n + sumEvenNumbers(n - 2);
            }
            else{
                return sumEvenNumbers(n - 1);
            }
    }
    public static void main(String[] args){
        int result = sumEvenNumbers(7);
        System.out.println(result);
    }
    
}
