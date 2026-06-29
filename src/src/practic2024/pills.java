
package practic2024;

public class pills extends Medicine {
    
    private int Quantity;

    public pills(int Quantity, String name, char risk, double price, Company CompanyName) {
        super(name, risk, price, CompanyName);
        this.Quantity = Quantity;
    }

    public int getQuantity() {
        return Quantity;
    }

    public void setQuantity(int Quantity) {
        this.Quantity = Quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    
    
    @Override
    public String Flavour() {
        return "No Flavour";
    }

    @Override
    public double Dosage() {
        return CONCENTRATION * (Quantity / 100.0);

    }

    @Override
    public String toString() {
        return super.toString()+"Quantity ="+Quantity; 
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
