
package lap1_hotel;
import java.util.Scanner;

public class Lap1_hotel {

    public static void main(String[] args) {
       Scanner input=new Scanner(System.in);
      System.out.println("Please enter number of rooms and standard room price: ");
        int numroom=input.nextInt();
        double price1=input.nextDouble();
        Hotel hotel1=new Hotel(numroom,price1);
       System.out.println("How many standard rooms would you like to book? ");
       int num=input.nextInt();
      boolean test= hotel1.bookRoom(num,"standard");
       if(test==true){
       System.out.println(num+" standard rooms have been booked ");
        }else System.out.println("Requested number of rooms exceeds availability" );
       
       
       System.out.println("How many suite rooms would you like to book? ");
       int num2=input.nextInt();
       boolean test2= hotel1.bookRoom(num2,"suite");
       if(test2==true){
       System.out.println(num2+" suite rooms have been booked ");
       }else System.out.println("Requested number of rooms exceeds availability" );
       
       System.out.println();
       System.out.println();
       hotel1.printInfo();
       
       
       
       
       
       
       
       
       
       
       
    }
    
}
