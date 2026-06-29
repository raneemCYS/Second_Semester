
package lap_3;

public class Car extends Vehicle {
    private int numOfDoors;

    public int getNumOfDoors() {
        return numOfDoors;
    }

    public void setNumOfDoors(int numOfDoors) {
        this.numOfDoors = numOfDoors;
    }

    public Car(int numOfDoors, String brand, String model, double price) {
        super(brand, model, price);
        this.numOfDoors = numOfDoors;
    }

    @Override
    public String toString() {
        return "brand :"+getBrand()+ " model :"+getModel()+" price:"+getPrice()+" number Of Doors :"+getNumOfDoors();
    }

    @Override
    public double calculateCost() {
        return getPrice()+(numOfDoors*500);
    }


   
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
