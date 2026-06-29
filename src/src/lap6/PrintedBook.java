
package lap6;

public class PrintedBook extends Book{
     
    private int size;

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public PrintedBook(int size, String title, String author, double price) {
        super(title, author, price);
        this.size = size;
    }

    @Override
    public String toString() {
        return super.toString()+ "size=" + size + '}';
    }

    @Override
    public double discount() {
       return  0.20;
    }

    @Override
    public double getFinalPrice() {
     return super.getPrice()-(super.getPrice()*discount())+20;
   
   }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
