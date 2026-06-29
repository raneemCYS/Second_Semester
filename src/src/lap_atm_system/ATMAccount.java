
package lap_atm_system;

public class ATMAccount {
    
    private String accountNumber;
    private String holderName;
    private double balance ;
    private boolean active  ;
    ///////constructor
    public ATMAccount(String accountNumber,String holderName,double balance,boolean active ){
    this.accountNumber=accountNumber;
    this.holderName=holderName;
    this.balance=balance ;
    this.active=active  ; }
    public ATMAccount(String accountNumber,String holderName,double balance){
    this(accountNumber,holderName,balance,false);}
    public ATMAccount(String accountNumber,String holderName){
    this(accountNumber,holderName,1000.0,false);}
     ///GET
     public String getAccountNumber(){
     return accountNumber; }
     public String getHolderName(){
     return holderName; }
     public double getBalance() {
     return balance; }
     ////SET
     public void setAccountNumber(String accountNumber){
    this.accountNumber=accountNumber; }
    public void setHolderName(String holderName){
    this.holderName=holderName; }
    public void setBalance(double balance){
        if (balance>=0){
    this.balance=balance; }}
   /////methods
    public void activateAccount(){
    if (active==true ){
    System.out.println("Account is already active");
    
    }else active=true;}
    
    public void deactivateAccount(){
    active=false;}
    public void withdraw(double amount){
    if (active==true){if (amount>0){if (amount<=balance){balance-=amount;}
    else System.out.println("Insufficient balance");}else System.out.println("Invalid withdrawal amount");}
    else System.out.println("Account is not active");}
        
        public void displayInfo(){
            String ac=" ";
        if (active==true){
        ac="active";}else ac="not active";
        
        System.out.println("********ATM Transaction System*********");
        System.out.println("holder name is :"+holderName);
        System.out.println("account number : "+accountNumber);
        System.out.println("Account state : "+ ac);
        System.out.println("total balance in the account : "+balance);
        
     
        }
        
        
        
        
        
        
        

    
   
    
    
    
    
    
    
    
    }
   
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
        
        
        
        

