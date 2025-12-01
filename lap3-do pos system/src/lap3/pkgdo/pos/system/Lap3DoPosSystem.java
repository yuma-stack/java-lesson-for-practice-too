/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lap3.pkgdo.pos.system;

import java.util.Scanner;

/**
 *
 * @author Administrator
 */
public class Lap3DoPosSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner cin = new Scanner(System.in);
        while (true) {

            System.out.println("---------------pos system--------------------");
            System.out.println("1. AddProduct");
            System.out.println("2. Show Product");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Search Product");
            System.out.println("6. Exit");
            System.out.println("---------------------------------------------");

            int option;
            System.out.print("Please select option :");
            option = Integer.valueOf(cin.nextLine());
            Product product = new Product();
            switch (option) {
                case 1 :
                    product.AddProduct();
                break;
                case 2 :
                    product.ShowProduct();
                break;
                case 3:
                    product.UpdateProduct();
                break;
                case 4 :
                    product.DeleteProduct();
                break;
                case 5:
                    product.SearchProduct();
                break;
                default :
                    throw new AssertionError();

            }
        }
    }

}
