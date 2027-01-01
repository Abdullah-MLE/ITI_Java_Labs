package Models;
public class Item {
     private int item_id;
    private String title;
    private int number_of_copies;
    private String item_type;
    private String added_by;

    public Item(int item_id, String title, int number_of_copies, String item_type, String added_by) {
        this.item_id = item_id;
        this.title = title;
        this.number_of_copies = number_of_copies;
        this.item_type = item_type;
        this.added_by = added_by;
    }

    public int getItemId() {
        return item_id;
    }

    public void setItemId(int item_id) {
        this.item_id = item_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getNumberOfCopies() {
        return number_of_copies;
    }

    public void setNumberOfCopies(int number_of_copies) {
        this.number_of_copies = number_of_copies;
    }

    public String getItemType() {
        return item_type;
    }

    public void setItemType(String item_type) {
        this.item_type = item_type;
    }

    public String getAddedBy() {
        return added_by;
    }

    public void setAddedBy(String added_by) {
        this.added_by = added_by;
    }
}
