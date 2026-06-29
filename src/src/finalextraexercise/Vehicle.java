package finalextraexercise;

public abstract class Vehicle implements Insurable {

    protected String model;
    double price;
    private static int VehicleCount;
    private Owner owner;

    public Vehicle(String model, double price, Owner owner) {
        this.model = model;
        this.price = price;
        this.owner = owner;
        VehicleCount++;
    }

    public Vehicle() {
        this(" ", 0.0, null);
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public static int getVehicleCount() {
        return VehicleCount;
    }

    public static void setVehicleCount(int VehicleCount) {
        Vehicle.VehicleCount = VehicleCount;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    public Vehicle(Vehicle v) {
        this(v.model, v.price, v.owner);
    }

    public final void DISPLAY_VEHICLE_TYPE() {
        System.out.println("The vehicle model: " + model);

    }

    @Override
    public String toString() {
        return "model=" + model + ", price=" + price + owner.toString();
    }

}
