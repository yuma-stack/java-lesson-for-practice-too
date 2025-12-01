/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package oop_inheritance;

/**
 *
 * @author Administrator
 */
class Person{
    String name;
    //Create constrator
    Person(String name){this.name = name;}
    void displayName(){
        System.out.print("Name: " + name);
    }
    //Display Constrator 
}
class Student extends Person{
    String major;
    Student(String name, String major){
        super(name);
        this.major = major;
    }
    
    void displayName() {
        
        super.displayName();
        System.out.println("Major: " + major);
    }
}
public class Oop_inheritance {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Student st = new Student("san tola","cs");
        st.displayName();
        
    }
    
}
