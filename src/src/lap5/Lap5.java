
package lap5;

public class Lap5 {

    public static void main(String[] args) {
           Library l=new Library();
        
            PrintedBook b1=new  PrintedBook (300, 892930, "JAVA",30.0, new Date(9,9,2016), 2);
            EBook b2=new EBook(90.9, 145678, "math", 10, new Date(9,8,2021), 3);
            Book b3=new Book(40,"nasa", 29,new Date(1, 2, 2026), 4);
            
             l.addBook(b1);
             l.addBook(b2);
             l.addBook(b3);
             l.printAllBooks();
             System.out.println( l.calculateTotalLateFees());
             l.removeOldBooks(3650);
             l.printAllBooks();
            
             l.clearLibrary();
             System.out.println("Is library empty?: " + l.isLibraryEmpty());
             
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
