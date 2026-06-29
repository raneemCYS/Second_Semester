
package casestudy5;


public class HourlyEmployee extends Employee{
    
    private double wage;
    private double hours;

    public double getWage() {
        return wage;
    }

    public void setWage(double wage) {
        this.wage = wage;
    }

    public double getHours() {
        return hours;
    }

    public void setHours(double hours) {
        this.hours = hours;
    }

    public HourlyEmployee(double wage, double hours, String firstName, String lastName, String socialSecurityNumber) {
        super(firstName, lastName, socialSecurityNumber);
        this.wage = wage;
        this.hours = hours;
    }

    @Override
    public String toString() {
        return super.toString()+"wage: "+wage+"hours :"+hours;
    }
    
    @Override
     public double earnings(){
     if(hours<=40){
     return hours*wage;}else{return 40*wage+(hours-40)*wage*1.5;}
 
     }
    
    
}
