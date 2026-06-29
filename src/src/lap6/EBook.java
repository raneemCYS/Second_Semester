
package lap6;


public class EBook extends Book{
    private double  fileSize;

    public EBook(double fileSize, String title, String author, double price) {
        super(title, author, price);
        this.fileSize = fileSize;
    }

    @Override
    public String toString() {
        return super.toString()+"file Size :"+fileSize; 
    }

    @Override
    public double discount() {
       return 0.10;
    }

    @Override
    public double getFinalPrice() {
        return super.getPrice()-(super.getPrice()*discount());
    }

    public double getFileSize() {
        return fileSize;
    }

    public void setFileSize(double fileSize) {
        this.fileSize = fileSize;
    }
    
    
}
