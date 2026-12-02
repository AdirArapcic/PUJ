public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(String title, String itemID, int issueNumber) {
        super(title, itemID);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    @Override
    public void displayInfo() {
        System.out.println("Magazine ID: " + getItemID() + ", Title: " + getTitle() + ", Issue Number: " + issueNumber + ", Status: " + getStatus());
    }
}
