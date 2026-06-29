
package quiztest_2;


public class QuizTest_2 {

    public static void main(String[] args) {
       
        System.out.println("Total Memberships (before):"+Membership.getTotalMemberships());
        Membership m1 = new Membership("r3578","nora",400);
        Membership m2 = new Membership("r3578","ahmad",900);
        Membership m3 = new Membership("p23444","sara",200);
        Membership m4 = new Membership("in64d","rana",750);
        System.out.println("Total Memberships (after):"+Membership.getTotalMemberships());
        Membership[] arr=new Membership[4];
        arr[0]=m1;
        arr[1]=m2;
        arr[2]=m3;
        arr[3]=m4;
           
        
        Gym g1=new Gym("fit body",arr);
        
        g1.displayInfo();
        arr[1].setFee(450.0);
        System.out.println("Updated fee for second membership :"+arr[1].getFee()) ;
        System.out.println("total PremiumMembers in the gym :"+g1.countPremiumMembers());
        
    }}
    

