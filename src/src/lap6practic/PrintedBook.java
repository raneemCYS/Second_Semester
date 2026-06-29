
package lap6practic;

public class PrintedBook extends Book {
    private int size ;

    public PrintedBook(int size, String title, String author, double price) {
        super(title, author, price);
        this.size = size;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
    @Override
    public double discount() {
        return  0.20   ;
    }

    @Override
    public double getFinalPrice() {
    return (super.getPrice()-(discount()*super.getPrice()))+20;
    }

    @Override
    public String toString() {
        return super.toString()+", size :"+size; }
    
}
