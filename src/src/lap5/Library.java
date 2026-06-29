
package lap5;

import java.util.ArrayList;
public class Library {
    private ArrayList<Book> books;

    public Library() {
        this.books = new ArrayList<Book>();
    }

    public void addBook(Book b) {

        books.add(b);
    }

    public void addBookAtPosition(Book b, int index) {
      if(index>books.size()||index <0){System.out.println("Invalid index");}
      else{ books.add(index, b);}
    }

    public void removeOldBooks(int maxDays) {
        for (int i=books.size()-1;i>=0;i--) {
            if (books.get(i).isOldBook(maxDays)) {
                books.remove(i);
            }
        }
    }

    public void clearLibrary() {
        books.clear();
    }

    public boolean isLibraryEmpty() {

        return books.isEmpty();
    }

    public double calculateTotalLateFees()  {
        double total=0;
        for (Book i : books) {
         total+= i.calculateLateFee();
            }return total;
        }
    
   
    public void printAllBooks() {
  if (this.isLibraryEmpty()){System.out.println("No books yet!");}else{
        for (Book i : books) {
            System.out.println(i);
            System.out.println("------------------------");
            
        }}
    }}


    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

