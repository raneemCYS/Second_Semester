package lap7;

import java.util.ArrayList;

public class Store {

    private ArrayList<Product> products;

    public Store(ArrayList<Product> products) {
        this.products = products;
    }

    public ArrayList<Product> getProduct() {
        return products;
    }

    public void setProduct(ArrayList<Product> products) {
        this.products = products;
    }

    public Store() {
     this.products=new ArrayList<Product>();
    }

    public void addProduct(Product p) {
      
            products.add(p);
       
    }

    public void removeProduct(Product p) {
        if (p != null && products != null) {
            products.remove(p);
        }

    }

    public void displayStore() {

        for (int i=0;i<products.size();i++) {
            
             System.out.println("product ( "+ (i+1)+" )");
            System.out.println(products.get(i).toString());
            System.out.println("--------------------");
         
        }
        }
    public double findMaxPrice() {
       if(products.isEmpty()){return 0;}
        
        double max = products.get(0).calculateFinalPrice();

        for (Product p : products) {

            if (max < p.calculateFinalPrice()) {
                max = p.calculateFinalPrice();
            }

        }
        return max;

    }

 public double calculateTotalValue() {
    double total = 0;
    for (Product p : products) {
        total += p.calculateFinalPrice();
    }
    return total;
}
        
        
   }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

