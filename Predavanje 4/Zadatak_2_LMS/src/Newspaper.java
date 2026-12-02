public class Newspaper extends LibraryItem {
    private String publicationDate;

    public Newspaper(String title, String itemID, String publicationDate) {
        super(title, itemID);
        this.publicationDate = publicationDate;
    }

    public String getPublicationDate() {
        return publicationDate;
    }

    @Override
    public void displayInfo() {
        System.out.println("Newspaper ID: " + getItemID() + ", Title: " + getTitle() + ", Date: " + publicationDate + ", Status: " + getStatus());
    }
}
