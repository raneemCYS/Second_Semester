
package caseestudy3;


public class Employee extends Person {
    
    private double salary;

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            this.salary = 1;
            System.out.println("Invalid salary.Set to 1.");
        }
       
    }
    public Employee(double salary,String name, int id){
    super(name,id);
    this.salary=salary;   }
    
 
    
    
    
    
    @Override
    public String toString() {
        return "Employee [name= " + getName() + " , id=" + getId() + ", salary :"+getSalary()+"] ";
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
