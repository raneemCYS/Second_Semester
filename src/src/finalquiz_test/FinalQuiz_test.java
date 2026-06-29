
package finalquiz_test;

public class FinalQuiz_test {

    public static void main(String[] args) {
       
        System.out.println("Total Products Created:" + Product.getTotalProducts());
        Product p1 = new Product("laptop", 3, 6.0, "D8639");
        Product p2 = new Product("tea", 7, 9.5, "PU6336");
        Product[] arr = new Product[2];
        arr[0] = p1;
        arr[1] = p2;
        Store s = new Store("Amzon", arr);
        s.displayInfo();
        arr[0].setQuantity(7);
        System.out.println("Updated Quantity of Second Product :" + arr[0].getQuantity());
        System.out.println("Total Inventory Value :" + s.calculateInventory());


        
        
        
        
        
        
        
        
    }
    
}
