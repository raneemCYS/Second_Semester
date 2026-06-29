package lap7practic;

public class Dessert extends FoodItem {

    private int sugerLevel;

    public Dessert() {
    }

    public Dessert(int sugerLevel) {
        this.sugerLevel = sugerLevel;
    }

    public Dessert(int sugerLevel, String name, double price) {
        super(name, price);
        this.sugerLevel = sugerLevel;
    }

    @Override
    public String toString() {
        return super.toString()+"suger Level :"+sugerLevel;}

    @Override
    public double calculateFinalPrice() {
       
        double p = super.price - (super.price * applyDiscount());

        if (sugerLevel > 50) {
            p += 15;

        }
        return p;
    }

    @Override
    public double applyDiscount() {
        return 0.20;

    }
    
    
    
    
    
}
