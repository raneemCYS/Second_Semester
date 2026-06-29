
package lap4_practic;

public class ExpressDelivery extends Delivery {

    private double expressRate;

    public ExpressDelivery(double expressRate, String trackingNumber, double weight, double baseFee) {
        super(trackingNumber, weight, baseFee);
        this.expressRate = expressRate;

    }

    public double getExpressRate() {
        return expressRate;
    }

    public void setExpressRate(double expressRate) {
        this.expressRate = expressRate;
    }

    @Override
    public double calculateCost() {

        return getBaseFee() + (getWeight() * expressRate);
    }

    @Override
    public String getDeliveryType() {
        return "Express Delivery";
    }

    @Override
    public String toString() {

        return super.toString() + "\nExpressDelivery{" + "expressRate=" + expressRate + '}';
    }

}
