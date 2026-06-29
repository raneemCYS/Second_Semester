package casestudy_4;

public class LibraryItem {

    protected int itemId;
    protected String title;

    public LibraryItem(int itemId, String title) {
        this.itemId = itemId;
        this.title = title;
    }

    public String getType() {

        return "library Item";

    }

    @Override
    public String toString() {

        return " Library Item(item Id :" + itemId + " title: " + title + ")";

    }

    @Override
    public boolean equals(Object obj) {

        if (this.itemId == ((LibraryItem) obj).itemId) {
            return true;
        } else {
            return false;
        }
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

}
