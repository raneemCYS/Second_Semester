package lap7;

public class ElectronicProduct extends Product implements Discountable {

    private int warrantyYears;

    public ElectronicProduct(int warrantyYears, String name, String brand, int price) {
        super(name, brand, price);
        this.warrantyYears = warrantyYears;
    }

    public ElectronicProduct() {
        
    }

    @Override
    public String toString() {
        return super.toString() + " warranty Years = " + warrantyYears + calculateFinalPrice()+"}";
    }

    public double calculateFinalPrice() {
        double finalPrice =super.getPrice()-(applyDiscount() * super.getPrice());

        if (super.getPrice()> 1500) {
            finalPrice += 50;
        }

        return finalPrice;
    }

    @Override
    public double applyDiscount() {
        if (warrantyYears > 2) {
            return 0.18;
        } else {
            return 0.12;
        }

    }

    public int getWarrantyYears() {
        return warrantyYears;
    }

    public void setWarrantyYears(int warrantyYears) {
        this.warrantyYears = warrantyYears;
    }

}
