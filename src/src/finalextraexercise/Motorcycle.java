package finalextraexercise;

public class Motorcycle extends Vehicle {

    @Override
    public double calculateInsurance() {
        return super.price + (super.price * 0.5);
    }

    @Override
    public String toString() {
        return super.toString();
    }

}
