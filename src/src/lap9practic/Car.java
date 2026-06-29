
package lap9practic;
public class Car extends Vehicle {
    private int numOfDoors;
    
    // Constructors with throws
    public Car() {
        super();
        this.numOfDoors = 4;
    }
    
    public Car(String model, double price, int numOfDoors) throws IllegalArgumentException {
        super(model,price);
        setNumOfDoors(numOfDoors);
    }
    
    // Getter
    public int getNumOfDoors() {
        return numOfDoors;
    }
    
    // Setter with throw
    public void setNumOfDoors(int numOfDoors) throws IllegalArgumentException {
        if (numOfDoors <= 0) {
            throw new IllegalArgumentException("Number of doors must be positive: " + numOfDoors);
        }
        this.numOfDoors = numOfDoors;
    }
    
    @Override
    public String toString() {
        return "C " + super.toString() + " " + numOfDoors;
    }
}
