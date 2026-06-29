
package lap6;
import java.util.*;
public class Library {
     private  ArrayList<Book> books;

    public Library(ArrayList<Book> books) {
        this.books =books;
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public void setBooks(ArrayList<Book> books) {
        this.books = books;
    }
    
    public void addBook(Book b){
    books.add(b);
    
    }
    
     public void  removeBook(Book b){
    books.remove(b);
    
    }
   public void displayLibrary(){
   if(!books.isEmpty()){
   for(Book b:books){
   System.out.println(b);
   System.out.println("-----------------");
   }
   }}
  
     public double calculateTotalValue() {
   double total=0;
   for(Book b:books){
   total+=b.getFinalPrice();
   }
   return total;
   }
  
    public Book getCheapestBook()  {
    if(books.isEmpty()){return null;}
    else{
    Book min=books.get(0);
    for(Book b:books){
    if(min.getFinalPrice()>b.getFinalPrice()){
        min=b;
        
    }} return min;} }
    
    
   
    
   
}