
package casestudy_4;


public class TestLibrarySystem {

    public static void main(String[] args) {
      LibrarySystem s1=new LibrarySystem();
      s1.addItem(new Book(101, "Java Basics", "Liang"));
      s1.addItem(new DVD(202, "OOP Concepts", 90)); 
      s1.addItem(new Book(303, "Data Structures", "Goodrich"));  
      s1.addItem(new DVD(202, "Duplicate DVD", 60) );  
        
      s1.shuffleItems();
     s1.countBooks();
     s1.countDVD();
     s1.printAllItemTypes();
      s1.useItems();
      s1.maxItemId();
        
        
        
        
        
        
        
        
        
    }
    
}
