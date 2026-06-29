package finalextraexercise;

public final class CAR extends Vehicle {

    public  static final int DISCOUNT = 1000;


    @Override
    public String toString() {
        return super.toString() + "DISCOUNT=" + DISCOUNT;
    }

    public void startMoving() {

        System.out.println("CAR is moving!");

    }

    @Override
    public double calculateInsurance() {
        return super.price- DISCOUNT;
    }

}
