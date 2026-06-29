
package lap5;


public class EBook extends Book {
    private double fileSize;

    public EBook(double fileSize, int bookId, String title, double price, Date publicationDate, int borrowedDays) {
        super(bookId, title, price, publicationDate, borrowedDays);
        this.fileSize = fileSize;
    }

   
    @Override
    public double calculateLateFee() {
      if (super.getBorrowedDays()>7){return 3; }else{return 1;}    }

    @Override
    public String toString() {
        return super.toString()+" file size ="+fileSize ; 
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
