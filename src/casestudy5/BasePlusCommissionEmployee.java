
package casestudy5;

public class BasePlusCommissionEmployee extends CommissionEmployee{
    
  private double baseSalary;  

    public BasePlusCommissionEmployee(double baseSalary, double grossSales, double commissionRate, String firstName, String lastName, String socialSecurityNumber) {
        super(grossSales, commissionRate, firstName, lastName, socialSecurityNumber);
        this.baseSalary = baseSalary;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }
    
    @Override
     public double earnings(){
     
     return super.earnings()+baseSalary;

     }

    @Override
    public String toString() {
        return super.toString()+"baseSalary= " + baseSalary; 
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
