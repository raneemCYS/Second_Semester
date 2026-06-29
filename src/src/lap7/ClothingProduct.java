
package lap7;

public class ClothingProduct extends Product implements Discountable {
    private int size;

    public ClothingProduct(int size, String name, String brand, int price) {
        super(name, brand, price);
        this.size = size;
    }

    public ClothingProduct() {
        
    }
    @Override
    public double applyDiscount() {
        if (size > 40) {
            return 0.30;
        } else {
            return 0.20;
        }

    }

    @Override
    public double calculateFinalPrice() {
    double finalPrice =super.getPrice()-(applyDiscount() * super.getPrice());

        if ( size > 40) {
            finalPrice += 20;
        }
        if (super.getPrice() < 100) {
            finalPrice -= 10;
        }
        return finalPrice;
    }

    @Override
    public String toString() {
        return super.toString()+" size = "+size+" Price = "+ calculateFinalPrice()+"}"; 
    }

  
}
