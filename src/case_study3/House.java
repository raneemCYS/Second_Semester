
package case_study3;

public class House {
 private Room[] room;
 private String houseName;   
    
    
  public House(String houseName,Room[] room){
  
 this.room=room;
  this.houseName= houseName; }  
      
  
  
  public void display(){
  System.out.println("the house name:"+getHouseName());
  System.out.println("rooms :");
  for(int i=0;i<room.length;i++){
    System.out.println((i+1)+"-- "+room[i].getRoomNumber());
  }  }
  


    public Room[] getRoom() {
        return room;
    }

    public void setRoom(Room[] room) {
        this.room = room;
    }

    public String getHouseName() {
        return houseName;
    }

    public void setHouseName(String houseName) {
        this.houseName = houseName;
    }
  
  
  
  
  
 }
    

