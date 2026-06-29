package practic2024;

public abstract class Medicine implements Caffeinated {

    protected String name;
    private char risk;
    private double price;
    private Company CompanyName;

    public Medicine(String name, char risk, double price, Company CompanyName) {
        this.name = name;
        this.risk = risk;
        this.price = price;
        this.CompanyName = CompanyName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public char getRisk() {
        return risk;
    }

    public void setRisk(char risk) {
        this.risk = risk;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Company getCompanyName() {
        return CompanyName;
    }

    public void setCompanyName(Company CompanyName) {
        this.CompanyName = CompanyName;
    }

    public final boolean safeForKids() {

        if (risk == 'D') {
            return true;
        } else {
            return false;
        }

    }

    public abstract String Flavour();

    @Override
    public String toString() {
        return "Name= " + name + " , risk=" + risk + " , price = " + price + CompanyName.toString();
    }

}
