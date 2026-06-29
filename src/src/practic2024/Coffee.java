package practic2024;

public class Coffee implements Caffeinated {

    private String roast;
    private int Degree;

    public Coffee(String roast, int Degree) {
        this.roast = roast;
        this.Degree = Degree;
    }

    public String getRoast() {
        return roast;
    }

    public void setRoast(String roast) {
        this.roast = roast;
    }

    public int getDegree() {
        return Degree;
    }

    public void setDegree(int Degree) {
        this.Degree = Degree;
    }

    @Override
    public double Dosage() {
        if (roast.equals("Dark")) {
            return 2.5;
        } else {
            return 4.5;
        }
    }

    @Override
    public String toString() {
        return "roast =" + roast + "  , Degree =" + Degree;
    }

}
