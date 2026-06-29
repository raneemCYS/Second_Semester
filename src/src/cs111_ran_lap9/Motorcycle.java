package cs111_ran_lap9;

public class Motorcycle extends Vehicle {

    private int engineCapacity;

    public Motorcycle(int engineCapacity, String brand, String model, double price)throws IllegalArgumentException {
        super(brand, model, price);
        setEngineCapacity(engineCapacity);
    }

    public int getEngineCapacity() {
        return engineCapacity;
    }

    public void setEngineCapacity(int engineCapacity) {
        if (engineCapacity <= 0) {
            throw new IllegalArgumentException("the engine Capacity must be  ≤ 0");
        } else {
            this.engineCapacity = engineCapacity;
        }
    }

    @Override
    public String toString() {
     return String.format("M %s %d", super.toString(),engineCapacity);
    }

}
