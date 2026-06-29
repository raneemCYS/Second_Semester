
package caseestudy3;

public class Student extends Person{
    private String major;

    public String getMajor() {
        return major;
    }

    public Student(String major, String name, int id) {
        super(name, id);
        this.major = major;
    }
    
    @Override
    public String toString() {
    return  "Student[name= "+getName()+" , id="+getId()+", major :"+getMajor()+"]"; }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
