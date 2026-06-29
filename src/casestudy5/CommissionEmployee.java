
package casestudy5;


public class CommissionEmployee extends Employee{
    
     private double grossSales;
    private double commissionRate;

    public double getGrossSales() {
        return grossSales;
    }

    public void setGrossSales(double grossSales) {
        this.grossSales = grossSales;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(double commissionRate) {
        this.commissionRate = commissionRate;
    }

    public CommissionEmployee(double grossSales, double commissionRate, String firstName, String lastName, String socialSecurityNumber) {
        super(firstName, lastName, socialSecurityNumber);
        this.grossSales = grossSales;
        this.commissionRate = commissionRate;
    }

    @Override
    public String toString() {
        return super.toString()+"grossSales :"+grossSales+"commission Rate :"+commissionRate; 
    }
    @Override
     public double earnings(){
     
     return grossSales*commissionRate;

     }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
