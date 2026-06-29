
package lap_3;


public class Motorcycle extends Vehicle{
  private int engineCapacity;   

    public int getEngineCapacity() {
        return engineCapacity;
    }

    public void setEngineCapacity(int engineCapacity) {
        this.engineCapacity = engineCapacity;
    }

    public Motorcycle(int engineCapacity, String brand, String model, double price) {
        super(brand, model, price);
        this.engineCapacity = engineCapacity;
    }

    @Override
    public String toString() {
        return "brand :"+getBrand()+ " model :"+getModel()+" price:"+getPrice()+" engine Capacity :"+getEngineCapacity(); 
    }

    @Override
    public double calculateCost() {
        return getPrice()+(engineCapacity*10); }
    
    
    
    
    
    
}
