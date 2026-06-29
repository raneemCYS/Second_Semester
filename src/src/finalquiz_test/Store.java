
package finalquiz_test;


public class Store {
    private String storeName;
    private Product[] product;

    public Store(String storeName, Product[] product) {
        this.storeName = storeName;
        this.product = product;
    }
    
    public void displayInfo() {
        System.out.println("Store name :" + storeName);
        System.out.println("----------Product Info-----------");
        for (int i = 0; i < product.length; i++) {

            product[i].displayInfo();

        }

    }
    
    public double calculateInventory(){
    
     double total=0;
     for (int i = 0; i < product.length; i++) {

            total+=product[i].getPrice()*product[i].getQuantity();
  
        }return total;    }
   
    
}
