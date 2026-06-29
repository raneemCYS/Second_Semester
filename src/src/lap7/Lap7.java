package lap7;

import java.util.ArrayList;

public class Lap7 {

    public static void main(String[] args) {

        Store s = new Store();
        ElectronicProduct p1 = new ElectronicProduct(10, "nana", "prada", 90);
        ElectronicProduct p2 = new ElectronicProduct(29, "rana", "coco", 230);
        ClothingProduct p3 = new ClothingProduct(16, "nora", "rare", 309);

        s.addProduct(p3);
        s.addProduct(p1);
        s.addProduct(p2);

        s.displayStore();
        System.out.println("maximum price :" + s.findMaxPrice());
        s.getProduct().get(2).setPrice(70);
        System.out.println("Total value of all products: " + s.calculateTotalValue());     
        s.removeProduct(p1);
        s.displayStore();

    }

}
