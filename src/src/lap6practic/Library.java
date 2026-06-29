package lap6practic;

import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    public Library(ArrayList<Book> books) {

        this.books = books;

    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public void setBooks(ArrayList<Book> books) {
        this.books = books;
    }

    public void addBook(Book b) {
        books.add(b);
    }

    public void removeBook(Book b) {
        if (b != null) {
            books.remove(b);
        }
    }

    
    public void  displayLibrary(){
    for(Book b:books){
        
        System.out.println(b);
        
        
        
    }
    
    
    
    }
  
    public double calculateTotalValue() {
        double total = 0;
        for (Book b : books) {

            total += b.getFinalPrice();

        }
        return total;
    }
    public Book getCheapestBook() {
       if(books.isEmpty())return null;
        
        Book min = books.get(0);
        for (int i = 0; i < books.size(); i++) {
            if (min.getFinalPrice() > books.get(i).getFinalPrice()) {

                min = books.get(i);
            }

        }
        return min;
    }


    
    
    
    
    
    
    
    
    
}
