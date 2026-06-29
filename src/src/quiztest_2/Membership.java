
package quiztest_2;


public class Membership {
    private final String MEMBER_ID;
    private String memberName;
    private double fee;
    private static int totalMemberships=0;

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName.toUpperCase();
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        if (fee < 1000 && fee > 100) {
            this.fee = fee;
        } else {
            System.out.println("Invalid fee");
        }
    }

    public static int getTotalMemberships() {
        return totalMemberships;
    }
    
    public Membership(String MEMBER_ID, String memberName, double fee) {

        setMemberName(memberName);
        setFee(fee);
        this.MEMBER_ID = MEMBER_ID;
        totalMemberships++;

    }

    public Membership() {

        this(" ", " ", 0.0);
    }

    public void displayInfo(){
    
    System.out.println("member ID : "+MEMBER_ID);
    System.out.println("member Name :"+memberName);
    System.out.println("fee :"+fee);
    
    }
  
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
