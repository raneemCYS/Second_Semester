package lap7practic;

public class Meal extends FoodItem {

    private int calories;

    public Meal(int calories) {
        this.calories = calories;
    }

    public Meal(int calories, String name, double price) {
        super(name, price);
        this.calories = calories;
    }

    public Meal() {
    }

    @Override
    public double calculateFinalPrice() {
        return super.price - (super.price * applyDiscount());

    }

    @Override
    public double applyDiscount() {
        return 0.10;

    }

    @Override
    public String toString() {
        return super.toString() + "calories :" + calories;
    }

}
