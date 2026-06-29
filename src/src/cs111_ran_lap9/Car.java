package cs111_ran_lap9;

public class Car extends Vehicle {

    private int numOfDoors;

    public Car(int numOfDoors, String brand, String model, double price)throws IllegalArgumentException{
        super(brand, model, price);
        setNumOfDoors( numOfDoors);
    }

    @Override
    public String toString() {
        return String.format("C %s %d", super.toString(),numOfDoors);

    }

    public int getNumOfDoors() {
        return numOfDoors;
    }

    public void setNumOfDoors(int numOfDoors) {
       if (numOfDoors <= 0) {
            throw new IllegalArgumentException("the number Of Doors must be  ≤ 0");
        } else {
            this.numOfDoors = numOfDoors;
        } 
    }

}
