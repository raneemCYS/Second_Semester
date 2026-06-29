
package lap6;

import java.util.ArrayList;

public class Lap6 {

    public static void main(String[] args) {
       
        Library l= new Library(new ArrayList<Book>());

        
        
        
        EBook ebook1 = new EBook(5.2, "Java Programming", "John Doe", 100);
        EBook ebook2 = new EBook(3.8, "Python Basics", "Jane Smith", 80);
        
         PrintedBook printed1 = new PrintedBook(350, "Data Structures", "Alan Turing", 120);
        
        l.addBook(ebook2);
        l.addBook(ebook1);
        l.addBook(printed1);
        
        System.out.println("=== All Books ===");
        l.displayLibrary();

        
         System.out.println("Total Value: $" + l.calculateTotalValue());

       
        System.out.println("Cheapest Book: " + l.getCheapestBook());
        
        l.removeBook(ebook2);
        
        l.displayLibrary();
        System.out.println("Is library empty? " + l.getBooks().isEmpty());
    }
        
    }
    
