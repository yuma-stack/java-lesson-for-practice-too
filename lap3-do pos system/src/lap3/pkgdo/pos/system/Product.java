/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lap3.pkgdo.pos.system;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Administrator
 */
public class Product {

    public int id;
    public String name;
    public int qty;
    public double price;
    public static ArrayList<Product> productLists = new ArrayList<>();

    Scanner cin = new Scanner(System.in);
    public double CalculateAmount() {
        return this.qty * this.price;
    }

    public void AddProduct() {
        System.out.println("------------------Add Product-------------");
        int n;
        
        System.out.print("Input Number of Record :");
        n = Integer.valueOf(cin.nextLine());
        for (int i = 0; i < n; i++) {
            Product product = new Product();
            System.out.print("Input Id: ");
            product.id = Integer.valueOf(cin.nextLine());
            System.out.print("Input Name: ");
            product.name = cin.nextLine();
            System.out.print("Input Qty: ");
            product.qty = Integer.valueOf(cin.nextLine());
            System.out.print("Input price: ");
            product.price = Double.valueOf(cin.nextLine());
            productLists.add(product);
            System.out.println("----------------- ");
        }
    }

    public void ShowProduct() {
        System.out.println("--------------------Product List------");
        System.out.println("------------------------------------------");
        String columnHeader = String.format("%s %15s %15s %15s %15s", "Id", "Name", "Qty", "Price", "TotalAmount");
        System.out.println(columnHeader);
        System.out.println("-----------------------------------------------");
        for (var item : productLists) {
            String rows = String.format("%s %15s %15s %15s %15s", item.id, item.name, item.qty, item.price, item.CalculateAmount());
            System.out.println(rows);
            System.out.println("-----------------------------------------------");
        }

    }
    
    public void UpdateProduct() {
        int product_id;
        System.out.print("Input Product ID to update : ");
        product_id = Integer.valueOf(cin.nextLine());
        boolean found = false;

        for (Product product : productLists) {
            if (product.id == product_id) {
                System.out.println("-------------- Update Product Details --------------");

                System.out.print("Input New Name: ");
                product.name = cin.nextLine();

                System.out.print("Input New Qty: ");
                product.qty = Integer.valueOf(cin.nextLine());

                System.out.print("Input New Price: $ ");
                product.price = Double.valueOf(cin.nextLine());

                System.out.println("Product updated successfully!");
                found = true;
                break; // Exit loop after updating
            }
        }

        if (!found) {
            System.out.println("Product ID not found!");
        }
    }
    
     public void DeleteProduct() {
        System.out.print("Input Product ID to delete: ");
        int product_id = Integer.parseInt(cin.nextLine());
        boolean found = false;

        for (int i = 0; i < productLists.size(); i++) {
            if (productLists.get(i).id == product_id) {
                productLists.remove(i); // Remove by index
                System.out.println("Product deleted successfully!");
                found = true;
                break; // Stop after deleting
            }
        }

        if (!found) {
            System.out.println("Product ID not found!");
        }
    }

    public void SearchProduct() {
        int product_id;
        System.out.print("Enter Product ID to search: ");
        product_id = Integer.parseInt(cin.nextLine());
        boolean found = false;

        for (int i = 0; i < productLists.size(); i++) {
            if (productLists.get(i).id == product_id) {
                System.out.println("----------------------------- Product Found ----------------------------------");
                System.out.println("------------------------------------------------------------------------------");
                System.out.format("%-10s %-15s %-15s %-15s %-15s", "Id", "Name", "Qty", "Price", "Amount");
                System.out.println("");
                System.out.println("------------------------------------------------------------------------------");
                System.out.format("%-10s %-15s %-15s %-15s %-15s", productLists.get(i).id, productLists.get(i).name, productLists.get(i).qty, productLists.get(i).price, productLists.get(i).CalculateAmount());
                System.out.println("");
                System.out.println("-------------------------------------------------------------------------------");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println(" Product ID not found!");
        }
    }

}
