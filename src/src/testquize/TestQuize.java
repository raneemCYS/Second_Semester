
package testquize;

import java.util.Scanner;
public class TestQuize {

    
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Total Products Created : "+ Product.getTotalProduct());
        System.out.println();
        Product p1=new Product("1234567","brUsh",5,2.5);
        Product p2=new Product("123123","shirt",4,3.0);
        Product[] arr=new Product[2];
        arr[0]=p1;
        arr[1]=p2;
        Store s1=new Store("Ran's Store",arr);
        s1.displayInfo();
        System.out.println("Updated Quantity of second Product:");
        int newQuantity=input.nextInt();
        arr[1].setQuantity(newQuantity);
        
        System.out.println("Total Inventory Value : "+s1.calculateInventoryValue());
    
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
