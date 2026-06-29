

package java_1;

public class Ran {
    
    //fileds
    
    String n;;
    int a;
    private double wight;
    
    //methods
    
    public void sing(){
    System.out.println("lalala ..");  }
    
    
    public Ran(String n,int a){
    this.n=n;
    this.a=a; }
      
    public Ran(int a){
    this(null,a);  }
  
    public double getwight(){
    return wight;   }

    public void setwight(double wight ){
    this.wight=wight;      }

 
    
}
