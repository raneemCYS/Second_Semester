
package casestudy5;

public class SalariedEmployee extends Employee{
    
    private double weeklySalary;

    public SalariedEmployee(double weeklySalary, String firstName, String lastName, String socialSecurityNumber) {
        super(firstName, lastName, socialSecurityNumber);
        this.weeklySalary = weeklySalary;
    }

    @Override
    public String toString() {
        return super.toString()+"weekly Salary :"+weeklySalary; 
    }
    @Override
     public double earnings(){
     
     return weeklySalary;

     }

    
}
