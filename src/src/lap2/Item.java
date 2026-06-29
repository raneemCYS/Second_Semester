
package lap2;


public class Item {
   private String name;
   private double price;

   
   
   
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }
    public Item() {
        this("null",0);
    }
    public void  showItemInfo(){
    System.out.println("Name:"+name); 
    System.out.println("price:"+price);  }
    
    
    public boolean isExpensive(double minPrice) {
        if (price >= minPrice) {
            return true;
        } else {
            return false;
        }

    }

}
