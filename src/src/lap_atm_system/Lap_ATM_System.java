
package lap_atm_system;

public class Lap_ATM_System {

    public static void main(String[] args) {
       ATMAccount account1 = new ATMAccount("ACC001", "Ali Ahmed", 5000.0, true);
       ATMAccount account2 = new ATMAccount("ACC002", "Sara Khalid", 3000.0);
       ATMAccount account3 = new ATMAccount("ACC003", "Mohammed Hassan");
          
       account1.displayInfo();
       account1.activateAccount();
       account1.withdraw(44.5);
       account1.displayInfo();
       account2.getAccountNumber();
        
        

    }
}
