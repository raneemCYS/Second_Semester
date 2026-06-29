
package lap6practic;


public class EBook extends Book {
    private double fileSize;

    public EBook(double fileSize, String title, String author, double price) {
        super(title, author, price);
        this.fileSize = fileSize;
    }

    public double getFileSize() {
        return fileSize;
    }

    public void setFileSize(double fileSize) {
        this.fileSize = fileSize;
    }

    @Override
    public double discount() {
        return 0.10  ;
    }

    @Override
    public double getFinalPrice() {
    return super.getPrice()-(discount()*super.getPrice());
    }

    @Override
    public String toString() {
        return super.toString()+", File Size :"+fileSize; }
    
}
