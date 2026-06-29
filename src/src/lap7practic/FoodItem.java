
package lap7practic;
 
public abstract class FoodItem implements Discountable{
    protected String name;
    protected double price;

    public FoodItem() {
    this("",0.0);}

    public FoodItem(String name, double price) {
        this.name = name;
        this.price = price;
    }
    public abstract double calculateFinalPrice();

    @Override
    public String toString() {
        return "name=" + name + ", price=" + price ;
    }
    
    
}
