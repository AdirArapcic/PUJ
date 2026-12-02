public class Book extends LibraryItem {
    private String author;

    public Book(String title, String itemID, String author) {
        super(title, itemID);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public void displayInfo() {
        System.out.println("Book ID: " + getItemID() + ", Title: " + getTitle() + ", Author: " + author + ", Status: " + getStatus());
    }
}
