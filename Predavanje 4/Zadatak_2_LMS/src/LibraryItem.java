public abstract class LibraryItem {
    private String title;
    private String itemID;
    private boolean isAvailable = true;

    public LibraryItem(String title, String itemID) {
        this.title = title;
        this.itemID = itemID;
    }

    public String getTitle() {
        return title;
    }

    public String getItemID() {
        return itemID;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public String getStatus() {
        if (isAvailable) {
            return "Available";
        } else {
            return "Borrowed";
        }
    }

    public void borrowItem() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Item borrowed.");
        } else {
            System.out.println("Item is already borrowed.");
        }
    }

    public void returnItem() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println("Item returned.");
        } else {
            System.out.println("Item is already available.");
        }
    }

    public void displayInfo() {
        System.out.println("Item ID: " + itemID + ", Title: " + title + ", Status: " + getStatus());
    }
}
