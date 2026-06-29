
package lap4_practic;

public class InternationalDelivery extends ExpressDelivery {

    private double customsFee;

    public InternationalDelivery(double customsFee, double expressRate, String trackingNumber, double weight, double baseFee) {
        super(expressRate, trackingNumber, weight, baseFee);
        this.customsFee = customsFee;
    }

    public double getCustomsFee() {
        return customsFee;
    }

    public void setCustomsFee(double customsFee) {
        this.customsFee = customsFee;
    }

    @Override
    public double calculateCost() {

        return getBaseFee() + (getWeight() * getExpressRate()) + customsFee;

    }

    @Override
    public String getDeliveryType() {
        return "International Delivery";
    }

    @Override
    public String toString() {
        return super.toString() + "\nInternationalDelivery{" + "customsFee=" + customsFee + '}';
    }

}
