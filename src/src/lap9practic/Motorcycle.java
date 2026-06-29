
package lap9practic;
public class Motorcycle extends Vehicle {
    private int engineCapacity;
    
    // Constructors with throws
    public Motorcycle() {
        super();
        this.engineCapacity = 0;
    }
    
    public Motorcycle(String model, double price, int engineCapacity) throws IllegalArgumentException {
        super(model, price);
        setEngineCapacity(engineCapacity);
    }
    
    // Getter
    public int getEngineCapacity() {
        return engineCapacity;
    }
    
    // Setter with throw
    public void setEngineCapacity(int engineCapacity) throws IllegalArgumentException {
        if (engineCapacity <= 0) {
            throw new IllegalArgumentException("Engine capacity must be positive: " + engineCapacity);
        }
        this.engineCapacity = engineCapacity;
    }
    
    @Override
    public String toString() {
        return "M " + super.toString() + " " + engineCapacity;
    }
}