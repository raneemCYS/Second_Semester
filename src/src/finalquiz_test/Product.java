
package finalquiz_test;


public class Product {
    private final String PRODUCT_ID;  
    private String name;
    private int quantity;
    private double price;
    private static int totalProducts;

    public Product(String name, int quantity, double price, String PRODUCT_ID) {
        setName(name);
        setQuantity(quantity);
        setPrice(price);
        this.PRODUCT_ID = PRODUCT_ID;
        totalProducts++;
    }

    public Product() {
        this(" ",0,0.0," ");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name!=null&&!name.isEmpty()){
          this.name = name.substring(0,1).toUpperCase()+name.substring(1).toLowerCase();}
        }
                  
                
  

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if(quantity>=0){this.quantity = quantity;}
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
       if (price<=0){System.out.println("Invalid price");} else {this.price = price;}
    }

    public static int getTotalProducts() {
        return totalProducts;
    }
    
    public void displayInfo(){
    
    System.out.println("Product ID :"+PRODUCT_ID);
    System.out.println("Name :"+name);
    System.out.println("Quantity :"+quantity);
    System.out.println("price :"+price);
    System.out.println("============================");
    
    }}
