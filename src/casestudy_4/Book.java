
package casestudy_4;

public class Book extends LibraryItem {

    private String author;

    public Book(int itemId,String title, String author) {

        super(itemId, title);
        this.author = author;

    }

    @Override

    public String toString() {

        return "Book (author :" + author + ")";

    }

    @Override
    public String getType() {

        return "Book";

    }

    public void read() {

        System.out.println("Reading the book...");

    }

}
