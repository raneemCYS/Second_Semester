
package lap1_hotel;

public class Hotel {
    
    private int rooms;
    private int standard;
    private int suite;
    private double price;
    //////CONSTRUCTOR
    public Hotel(){
    this.rooms=0;
    this.standard=0;
    this.suite=0;
    this.price=0.0; }
    public Hotel(int rooms, double price){
    this(); 
    this.rooms=rooms;
    this.price=price;}
    /////GET
    public int getRooms(){
    return rooms; }
    public int getStandard(){
    return standard; }
    public double getPrice(){
    return price; }
    public int getSuite(){
    return suite; }
    //////SET
    public void setRooms(int rooms){
    this.rooms=rooms; }
    public void setPrice(int price){
    this.price=price; }
    //////METHODS
     public int howManyBooked(){
     int total=standard+suite;
     return total; }
    public boolean bookRoom(int n, String type){
    int ava=rooms-(howManyBooked());
    if(n>0){if (n<=ava){
        
    switch(type){
            case "standard":standard=standard+n;break;
            case "suite":suite=suite+n;break;
            default:return false;
     }return true;}else return false; }else return false;   }
    
    public void printInfo(){
      
        System.out.println("****************Hotel Info ***************** ");
         System.out.println("The hotel has "+this.rooms+" rooms. ");
         System.out.println("Only "+howManyBooked()+" rooms have been booked.");
         
         double sPrice=this.price+(this.price*30/100);
         
         System.out.println(this.standard+" standard rooms with price = "+price+" SR per night ");
         System.out.println(this.suite+" suite rooms with price = "+sPrice+" SR per night ");
        }
}
