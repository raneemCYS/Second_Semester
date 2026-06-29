
package testquize;

public class Product {

    private final String PRODUCT_ID;
    private String name;
    private int quantity;
    private double price;
    private static int totalProduct = 0;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();

        }
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
      if (quantity<0) { System.out.println("Invalid quantity");}
   else{ this.quantity = quantity;} }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
     if (price<=0){System.out.println("Invalid price");}
     else {this.price = price; }}

    public static int getTotalProduct() {
        return totalProduct;
    }

    public Product(String PRODUCT_ID, String name, int quantity, double price) {
        this.PRODUCT_ID = PRODUCT_ID;
        setName(name);
        setQuantity(quantity);
        setPrice(price);
        totalProduct++;

    }

    public Product() {
        this(" ", " ", 0, 0.0);
    }

  public void displayInfo(){
  System.out.println("Product ID : "+PRODUCT_ID);
  System.out.println("name : "+name);
  System.out.println("quantity : "+quantity);
  System.out.println("price  : "+price);
  

  
  
  }
     
   
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
