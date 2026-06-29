
package case_study3;

public class Room {
    
    private int roomNumber;

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
       if (roomNumber>0){ this.roomNumber = roomNumber;
       }else System.out.println("invalid choice ");
           } 
        
        
       

    
    public Room(int roomNumber){
    
    setRoomNumber(roomNumber);
      }
    
  
    
    
    
}
