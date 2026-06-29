package lap4_practic;

import java.util.*;

public class Lap4_practice {

    public static void main(String[] args) {
//        Delivery d1=new Delivery("9090909", 9.0, 90.8);
//        ExpressDelivery e1=new ExpressDelivery(78, "9090909", 3.2, 30.0);
//        InternationalDelivery en1=new InternationalDelivery(89.6, 23.0, "67326", 7.8, 23.9);
//        

//        Delivery d1=new Delivery("9090909", 9.0, 90.8);
//        Delivery e1=new ExpressDelivery(78, "9090909", 3.2, 30.0);
//        Delivery en1=new InternationalDelivery(89.6, 23.0, "67326", 7.8, 23.9);
//        ArrayList<Delivery> arr=new ArrayList<>();
//        arr.add(new Delivery("9090909", 9.0, 90.8));
//        arr.add(new ExpressDelivery(78, "9090909", 3.2, 30.0));
//        arr.add(new InternationalDelivery(89.6, 23.0, "67326", 7.8, 23.9));
        Delivery[] deliveries = new Delivery[3];
        deliveries[0] = new Delivery("9090909", 9.0, 90.8);
        deliveries[1] = new ExpressDelivery(78, "77777775", 3.2, 30.0);
        deliveries[2] = new InternationalDelivery(89.6, 23.0, "67326", 7.8, 23.9);
        for (int x = 0; x < deliveries.length; x++) {
            System.out.println("name : " + deliveries[x].getClass().getSimpleName());
            System.out.println("Delivery Type: " + deliveries[x].getDeliveryType());
            System.out.println("cost :" + deliveries[x].calculateCost());
            System.out.println("===================================");
        }

        for (int x = 0; x < deliveries.length; x++) {
            if (deliveries[x] instanceof InternationalDelivery) {

                System.out.println("customs Fee for  International Delivery : " + ((InternationalDelivery) deliveries[x]).getCustomsFee());
            }
        }

        Delivery d1 = new Delivery("9090909", 80, 9.8);
        for (int i = 0; i < deliveries.length; i++) {

            boolean test = deliveries[i].equals(d1);
            if (test) {
                System.out.println(deliveries[i].getClass().getSimpleName() + " Aready exist");
            }
        }
        System.out.println(";;;;;;;;;;;;;;;;;;;;;;;;;;;;;");
        for (Delivery x : deliveries) {
            processDelivery(x);

        }

    }

    public static void processDelivery(Delivery d) {
        System.out.println("Delivery Type :" + d.getDeliveryType());
        System.out.println("Base Fee :" + d.getBaseFee());
        System.out.println("cost :" + d.calculateCost());
        System.out.println(";;;;;;;;;;;;;;;;;;;;;;;;;;;;;");
    }

}

        
        
        
        
    


