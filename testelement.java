
package vic.immutableelementclass;


public class testelement {
     public static void main(String[] args) {
        
        Element element1 = new Element("First", null);
        Element element2 = new Element("Second", element1);
        Element element3 = new Element("Third", element2);
        
        
        System.out.println("=== Testing Immutable Element Class ===");
        System.out.println("Element 3: " + element3);
        System.out.println("Element 3 next: " + element3.getNext());
        System.out.println("Element 3 next next: " + element3.getNext().getNext());
        
        
        System.out.println("\n=== Immutability Demo ===");
        System.out.println("Original element2 item: " + element2.getItem());
      
        System.out.println("Element2 still: " + element2.getItem() + " (cannot be changed)");
    }
}
    


