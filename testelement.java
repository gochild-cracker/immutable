/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vic.immutableelementclass;

/**
 *
 * @author Heifer
 */
public class testelement {
     public static void main(String[] args) {
        // Create a simple list
        Element element1 = new Element("First", null);
        Element element2 = new Element("Second", element1);
        Element element3 = new Element("Third", element2);
        
        // Test the elements
        System.out.println("=== Testing Immutable Element Class ===");
        System.out.println("Element 3: " + element3);
        System.out.println("Element 3 next: " + element3.getNext());
        System.out.println("Element 3 next next: " + element3.getNext().getNext());
        
        // Demonstrate immutability
        System.out.println("\n=== Immutability Demo ===");
        System.out.println("Original element2 item: " + element2.getItem());
        // element2 = new Element("Changed", null); // Can't change - fields are final!
        System.out.println("Element2 still: " + element2.getItem() + " (cannot be changed)");
    }
}
    

