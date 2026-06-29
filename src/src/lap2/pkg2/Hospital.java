
package lap2.pkg2;

public class Hospital {
     private String hospitalName;
     private Ward[] wards;

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public Hospital(String hospitalName, Ward[] wards) {
        this.hospitalName = hospitalName;
        this.wards = wards;
    }
    public void displayHospitalInfo(){
   
   System.out.println("hospital Name :"+hospitalName);
   for(int i=0;i<wards.length;i++){
   System.out.println("ward number "+(i+1)+": ");
   wards[i].displayWardInfo();
   
   

   System.out.println("-------------------"); 
   
   } }
    public int calculateTotalAvailableBeds() {
        int total = 0;
        
        for (Ward w :wards){
           int avi=w.getCapacity()-w.getOccupiedBeds();
           total+=avi;
        }
        
        return total;
    }

    public Ward findWard(int wardNumber){
   
    for (int i = 0; i < wards.length; i++) {
             if (wards[i]!=null&&wardNumber==wards[i].getWardNumber()){return wards[i];}
        }return null;
    
    
    
    
    }

    public Ward[] getWards() {
        return wards;
    }
     
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   }
    
    
    
    
    
    
    
    
    
    
    
    
    
    

