
package lap2.pkg2;
import java.util.Scanner;
public class Lap22 {
static Scanner input=new Scanner(System.in);
    public static void main(String[] args) {
       
        Ward[] arr=new Ward[3];
        arr[0]=new Ward(1,30,20);
        arr[1]=new Ward(2,40,30);
        arr[2]=new Ward(3,50,50);
        Hospital h1=new Hospital("life",arr);
        
        
        h1.displayHospitalInfo();
        
        System.out.println("Available Beds: "+h1.calculateTotalAvailableBeds());
        System.out.println("Enter new occupied beds for the second ward: ");
        int x=input.nextInt();
        arr[1].setOccupiedBeds(x);
        System.out.println("Enter new capacity for the second ward:");
        int y=input.nextInt();
        arr[1].setCapacity(y);
        h1.displayHospitalInfo();
        h1.calculateTotalAvailableBeds();
        System.out.println("Enter ward number to search: ");
        int u=input.nextInt();
        if (h1.findWard(u) == null)
            System.out.println("Ward not found.");
        else
            System.out.println("Ward was found.");
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
