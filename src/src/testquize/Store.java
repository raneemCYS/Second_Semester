
package testquize;


public class Store {
    
    private String storName;
    private Product[] product;
    
    public Store(String storName,Product[] product){
    this.product=product;
    this.storName=storName;
      }
    
  
        public void displayInfo() {
        System.out.println("stor Name : " + storName);
         System.out.println("----------------------");
        for (int i = 0; i < product.length; i++) {
            product[i].displayInfo();
          System.out.println("--------------------------------");
        }

    }
     public double calculateInventoryValue(){
      double total=0;
         for(int i=0;i<product.length;i++){
     total+= product[i].getPrice()*product[i].getQuantity();
  
  
      }
  return total;
      }
  
  
    
    
    
    
    
    
    
    
    
    
    
}
