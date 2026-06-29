package lap5;

public class Book {

    private int bookId;
    private String title;
    private double price;
    private Date publicationDate;
    private int borrowedDays;

    public Book(int bookId, String title, double price, Date publicationDate, int borrowedDays) {
        this.bookId = bookId;
        this.title = title;
        this.price = price;
        this.publicationDate = publicationDate;
        this.borrowedDays = borrowedDays;
    }

  

    @Override
    public String toString() {
        return "Book{" + "book Id=" + bookId + ", title=" + title + ", price=" + price + ", publication Date=" + publicationDate.toString() + '}';
    }

    public double calculateLateFee() {
        return 0;
    }

    public long getBookAgeInDays() {
        Date current = new Date(1, 3, 2026); // example current date 
        return publicationDate.differenceInDays(current);
    }
    
    
    public boolean isOldBook(int maxDays) {
        if (this.getBookAgeInDays() > maxDays) {
            return true;
        } else {return  false;}}

    public int getBorrowedDays() {
        return borrowedDays;
    }
            
     }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

