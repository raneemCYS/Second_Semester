package lap2.pkg2;

public class Ward {

    private int wardNumber;
    private int capacity;
    private int occupiedBeds;

    public int getWardNumber() {
        return wardNumber;
    }

    public void setWardNumber(int wardNumber) {
        if (wardNumber <= 0) {
            System.out.println("invalid number");
        } else {
            this.wardNumber = wardNumber;
        }
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity <= 0) {
            System.out.println("invalid number! Capacity must be greater than 0.");
        } else {
           this.capacity = capacity;
        }}

    public int getOccupiedBeds() {
        return occupiedBeds;
    }

    public void setOccupiedBeds(int occupiedBeds) {
      if (occupiedBeds<0 || occupiedBeds>capacity) {
            System.out.println("invalid number! Occupied beds cannot be negative or exceed capacity. ");
        } else {
           this.occupiedBeds = occupiedBeds;
    }}

    public Ward(int wardNumber, int capacity, int occupiedBeds) {
        this.wardNumber = wardNumber;
        this.capacity = capacity;
        this.occupiedBeds = occupiedBeds;
    }

   public void displayWardInfo(){
   
   System.out.println("ward Number :"+wardNumber);
   System.out.println("capacity :"+capacity);        
   System.out.println("occupied Beds :"+occupiedBeds);        
   int avi=getCapacity()-getOccupiedBeds();
   System.out.println("Available Beds: :"+avi); 
   
   
   }
   
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
