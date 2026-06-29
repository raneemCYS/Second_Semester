package cs111_ran_lap9;
import java.lang.IllegalArgumentException;
public class Vehicle {

    private String brand;
    private String model;
    private double price;

    public Vehicle(String brand, String model, double price)throws IllegalArgumentException {
        this.brand = brand;
        this.model = model;
       setPrice(price);
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("the price must be >0");
        } else {
            this.price = price;
        }
    }

     @Override
    public String toString() {
        return String.format("%s %s %f", brand, model, price);
    
    
    
    
    
    
    
    
    
    
    
    
    }}
    
    
    
    
    
    
    
    
    
    
    


