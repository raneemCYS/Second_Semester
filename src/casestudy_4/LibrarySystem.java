
package casestudy_4;

import java.util.*;

public class LibrarySystem {

    private ArrayList<LibraryItem> items;

   public LibrarySystem(){items=new  ArrayList<LibraryItem>();}

    public void addItem(LibraryItem item) {

        for (LibraryItem x : items) {
            if (x.equals(item)) {
                System.out.println("Item already exists" + item.getTitle());
                return;
            }
        }
        items.add(item);
        System.out.println(item.getTitle() + " item has been added");

    }

    public void printAllItemTypes() {

        for (LibraryItem x : items) {
            System.out.println("Type: " + x.getType());
            System.out.println(x);
            System.out.println("--------------------------------");
        }
    }

    public void useItems() {

        for (LibraryItem x : items) {
            if (x instanceof Book) {
                ((Book) x).read();
            }

            if (x instanceof DVD) {
                ((DVD) x).play();
            }

        }
    }

    public int countBooks() {
        int countBooks = 0;
        for (LibraryItem x : items) {
            if (x instanceof Book) {
                countBooks++;
            }

        }
        return countBooks;
    }

    public int countDVD() {
        int countDVD = 0;
        for (LibraryItem x : items) {
            if (x instanceof DVD) {
                countDVD++;
            }

        }
        return countDVD;

    }

    public void shuffleItems() {

        Collections.shuffle(items);
          for (LibraryItem x : items) {
            System.out.println(x);
            }

    }

    public void maxItemId() {

        ArrayList<Integer> IDS = new ArrayList<>();
        for (LibraryItem x : items) {
            IDS.add(x.itemId);

        }
        System.out.println("the max ID :" + Collections.max(IDS));

    }

}
