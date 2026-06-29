
package quiztest_2;

public class Gym {
    private String gymName;
    private Membership[] memberships;
    
    public Gym(String gymName,Membership[] memberships){
    this.memberships=memberships;
     }
    
        public void displayInfo() {

        System.out.println("gym Name : " + gymName);
        System.out.println("===========Memberships============" );
        for (int i = 0; i < memberships.length; i++) {

            memberships[i].displayInfo();

        }System.out.println("----------------------------" );}
    
    public double countPremiumMembers() {
        double total = 0;
        for (int i = 0; i < memberships.length; i++) {

            if (memberships[i].getFee() > 300) {
                total += memberships[i].getFee();
         }}return total; }   
   

      

    
   
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
