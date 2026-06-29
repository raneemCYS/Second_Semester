
package casestudy_4;

public class DVD extends LibraryItem {

    private int duration;

    public DVD(int itemId,String title, int duration) {

        super(itemId, title);
        this.duration = duration;

    }

    @Override

    public String toString() {

        return "DVD ( duration:" + duration + ")";

    }

    @Override
    public String getType() {

        return "DVD";

    }

    public void play() {

        System.out.println("Playing the DVD...");

    }

}
