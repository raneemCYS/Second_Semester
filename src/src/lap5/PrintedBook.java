
package lap5;


public class PrintedBook extends Book {
    
    private int pages;

    public PrintedBook(int pages, int bookId, String title, double price, Date publicationDate, int borrowedDays) {
        super(bookId, title, price, publicationDate, borrowedDays);
        this.pages = pages;
    }



    @Override
    public double calculateLateFee() {
        if (super.getBorrowedDays()>14){return 5; }else{return 2;}
         }
        
       

    @Override
    public String toString() {
        return super.toString()+"pages="+pages;
    }}
   
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

