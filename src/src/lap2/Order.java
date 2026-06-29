
package lap2;

public class Order {
    private int orderNumber;
    private Item item;

    public Order(int orderNumber,String name,double price) {
        this.orderNumber = orderNumber;
         item=new Item(name,price);
    }

    public Order(int orderNumber, Item item) {
        this.orderNumber = orderNumber;
        this.item = item;
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    public Item getItem() {
        return item;
    }

    public void printOrderInfo() {
        System.out.println("Order Number:" + getOrderNumber());
        item.showItemInfo();
    }

    public double calculateFinalPrice(double taxRate) {
        double finalPrice = item.getPrice() + (item.getPrice() * taxRate);
        
        return finalPrice;
    }

    
 }
    
    
    
    
    
    

