
package caseestudy3;


public class Person {
   private String name;
   private int id; 

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

   
    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public String toString() {
        return  "Person[name= "+getName()+" , id="+getId()+"]";  }
    
  
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
