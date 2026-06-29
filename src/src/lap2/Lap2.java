
package lap2;

public class Lap2 {

   
    public static void main(String[] args) {
      
     Order or1=new Order(2089,"raneem",40.9); 
     System.out.println(or1.getItem().isExpensive(90));
     or1.printOrderInfo();
     System.out.println("final price :"+or1.calculateFinalPrice(0.03));
     or1.getItem().setPrice(64.4);
     or1.printOrderInfo();   
    
     Item item=new Item()  ;
      Order or2=new Order(6678,item);     
      or2.printOrderInfo();
      
    }
    
}
