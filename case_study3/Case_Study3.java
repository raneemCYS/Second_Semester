
package case_study3;

public class Case_Study3 {

    
    public static void main(String[] args) {
       Room[] arr=new Room[3];

     arr[0] = new Room(100);
     arr[1] = new Room(200);
     arr[2] = new Room(300);
    
     House house1=new House("ran'S house",arr);
     arr[1].setRoomNumber(0);
     System.out.println("new updated room number:"+arr[1].getRoomNumber());
     arr[2].setRoomNumber(5); 
     System.out.println("new updated room number:"+arr[2].getRoomNumber());   
    house1.display();
        
        
        
        
        
        
        
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
}
