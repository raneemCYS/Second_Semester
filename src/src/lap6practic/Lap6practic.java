
package lap6practic;

import java.util.ArrayList;


public class Lap6practic {

    public static void main(String[] args) {
        Library l=new Library(new ArrayList<Book>());
        l.addBook(new EBook(86, "gg","ran",674));
        EBook b=new EBook(80, "ee","rana",611);
        l.addBook(b); 
        l.addBook(new PrintedBook(90,"ty","yay",24));
        l.displayLibrary();
        System.out.println("total value :"+l.calculateTotalValue());
         System.out.println(" cheapest book :"+l.getCheapestBook());
        l.removeBook(b);
        l.displayLibrary();
        System.out.println( l.getBooks().isEmpty());
       
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
