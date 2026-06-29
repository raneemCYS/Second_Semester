
package caseestudy3;

public class Undergrad extends Student{
    private int level;

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        if (level >= 1 && level <= 5) {this.level = level;
            
        } else {
           System.out.println("Invalid level. Must be between 1 and 5,");
        }
    }

    public Undergrad(int level, String major, String name, int id) {
        super(major, name, id);
       setLevel(level);
    }

    @Override
     public String toString() {
    return  "Undergred [name= "+getName()+" , id="+getId()+", major :"+getMajor()+", level :"+getLevel()+" ] "; }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
