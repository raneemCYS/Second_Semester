
package lap_3;

public class Lap_3 {

    public static void main(String[] args) {
        Car c1 = new Car(2, "BMW", "2020", 3300.56);
        Motorcycle m1 = new Motorcycle(454, "moto", "1900", 330.5);
       System.out.println(c1);
      System.out.println(m1);
    System.out.println("the cost for the motocycle:"+m1.calculateCost());
    System.out.println("the cost for the car:"+c1.calculateCost());
    Vehicle[] arr=new Vehicle[2];
    arr[0]=c1;
    arr[1]=m1;
    for(int i=0;i<arr.length;i++){
        System.out.println("Vehicle ("+(i+1)+"):"+arr[i].getClass().getSimpleName());

    
    
    
    
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    }
    
}
