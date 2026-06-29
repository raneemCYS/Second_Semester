package practic2024;

public class Drops extends Medicine {

    private static int NumberOfdrops;

    public Drops(String name, char risk, double price, Company CompanyName) {
        super(name, risk, price, CompanyName);
    }

    public static int getNumberOfdrops() {
        return NumberOfdrops;
    }

    public static void setNumberOfdrops(int NumberOfdrops) {
        Drops.NumberOfdrops = NumberOfdrops;
    }

    @Override
    public String Flavour() {
        return "Strawberry Flavour";
    }

    @Override
    public double Dosage() {
        return CONCENTRATION*NumberOfdrops;

    }

    @Override
    public String toString() {
        return super.toString()+"Number Of drops ="+NumberOfdrops; 
    }

    
    
}
