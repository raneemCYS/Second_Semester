package lap4_practic;

public class Delivery {

    private String trackingNumber;
    private double weight;
    private double baseFee;

    public Delivery(String trackingNumber, double weight, double baseFee) {
        this.trackingNumber = trackingNumber;
        this.weight = weight;
        this.baseFee = baseFee;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public void setBaseFee(double baseFee) {
        this.baseFee = baseFee;
    }

    public void shipPackage() {
        System.out.println("Package shipped successfully");

    }

    public double calculateCost() {
        return baseFee;
    }

    public String getDeliveryType() {
        return "Standard Delivery";
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Delivery) {
            if (((Delivery) o).trackingNumber.equals(this.trackingNumber)) {
                return true;
            }

        }

        return false;
    }

    @Override
    public String toString() {
        return "Delivery{" + "trackingNumber=" + trackingNumber + ", baseFee=" + baseFee + '}';
    }

}
