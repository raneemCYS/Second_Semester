
package caseestudy3;


public class Faculty extends Employee {
    private String rank;

    public Faculty(String rank, double salary, String name, int id) {
        super(salary, name, id);
        this.rank = rank;
    }
    public String getRank(){
    return rank;   
    }
    
    @Override
    public String toString() {
        return "Faculty [name= " + getName() + " ,id= " + getId() + " ,salary : "+getSalary()+", rank: "+getRank()+" ]";
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
