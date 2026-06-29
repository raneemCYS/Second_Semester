
package lap9practic;




public class Vehicle {
    private String model;
    private double price;
    
    // ✅ Constructor بدون معاملات (default)
    public Vehicle() {
        this.model = "";
        this.price = 0.0;
    }
    
    // ✅ ✅ ✅ هذا هو الconstructor المطلوب
    public Vehicle(String model, double price) throws IllegalArgumentException {
        this.model = model;
        setPrice(price);  // استدعاء setter للتحقق
    }
    
    // Setters مع throw
    public void setPrice(double price) throws IllegalArgumentException {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
        this.price = price;
    }
    
    // Getters
    public String getModel() {
        return model;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setModel(String model) {
        this.model = model;
    }
    
    @Override
    public String toString() {
        return model + " " + price;
    }
}