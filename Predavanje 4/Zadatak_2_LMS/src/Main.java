import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<LibraryItem> libraryItems = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("LibraryItems.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String type = parts[0];
                String title = parts[1];
                String itemID = parts[2];

                LibraryItem item = null;
                if (type.equals("BOOK")) {
                    String author = parts[3];
                    item = new Book(title, itemID, author);
                } else if (type.equals("MAGAZINE")) {
                    int issueNumber = Integer.parseInt(parts[3]);
                    item = new Magazine(title, itemID, issueNumber);
                // 1. Dodavanje novina
                } else if (type.equals("NEWSPAPER")) {
                    String publicationDate = parts[3];
                    item = new Newspaper(title, itemID, publicationDate);
                }
                if (item != null) {
                    // Stari redovi bez statusa su i dalje ispravni
                    if (parts.length > 4 && parts[4].equals("false")) {
                        item.setAvailable(false);
                    }
                    libraryItems.add(item);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        // Display all items
        for (LibraryItem item : libraryItems) {
            item.displayInfo();
        }
        Scanner scanner = new Scanner(System.in);
        String choice;
        do {
            System.out.println("\n1. Count items");
            System.out.println("2. Search by title or ID");
            System.out.println("3. Borrow item");
            System.out.println("4. Return item");
            System.out.println("5. Display all items");
            System.out.println("0. Save and exit");
            System.out.print("Choice: ");
            choice = scanner.nextLine();

            if (choice.equals("1")) {
                countItems(libraryItems);
            } else if (choice.equals("2")) {
                System.out.print("Enter title or ID: ");
                searchItem(libraryItems, scanner.nextLine());
            } else if (choice.equals("3")) {
                System.out.print("Enter item ID: ");
                borrowOrReturn(libraryItems, scanner.nextLine(), true);
            } else if (choice.equals("4")) {
                System.out.print("Enter item ID: ");
                borrowOrReturn(libraryItems, scanner.nextLine(), false);
            } else if (choice.equals("5")) {
                for (LibraryItem item : libraryItems) {
                    item.displayInfo();
                }
            } else if (choice.equals("0")) {
                saveItems(libraryItems);
            } else {
                System.out.println("Invalid choice.");
            }
        } while (!choice.equals("0"));
        scanner.close();
    }

    // 2. Brojanje stavki prema vrsti
    public static void countItems(ArrayList<LibraryItem> libraryItems) {
        int books = 0;
        int magazines = 0;
        int newspapers = 0;
        for (LibraryItem item : libraryItems) {
            if (item instanceof Book) {
                books++;
            } else if (item instanceof Magazine) {
                magazines++;
            } else if (item instanceof Newspaper) {
                newspapers++;
            }
        }
        System.out.println("Books: " + books);
        System.out.println("Magazines: " + magazines);
        System.out.println("Newspapers: " + newspapers);
    }

    // 3. Pretrazivanje po naslovu ili ID-u
    public static void searchItem(ArrayList<LibraryItem> libraryItems, String search) {
        boolean found = false;
        for (LibraryItem item : libraryItems) {
            if (item.getTitle().equalsIgnoreCase(search) || item.getItemID().equalsIgnoreCase(search)) {
                item.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Item not found.");
        }
    }

    // 4. Posudjivanje ili vracanje po ID-u
    public static void borrowOrReturn(ArrayList<LibraryItem> libraryItems, String id, boolean borrow) {
        for (LibraryItem item : libraryItems) {
            if (item.getItemID().equalsIgnoreCase(id)) {
                if (borrow) {
                    item.borrowItem();
                } else {
                    item.returnItem();
                }
                return;
            }
        }
        System.out.println("Item not found.");
    }

    // 5. Spremanje stavki u datoteku
    public static void saveItems(ArrayList<LibraryItem> libraryItems) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("LibraryItems.txt"))) {
            for (LibraryItem item : libraryItems) {
                String data = item.getTitle() + "," + item.getItemID();
                if (item instanceof Book) {
                    Book book = (Book) item;
                    bw.write("BOOK," + data + "," + book.getAuthor());
                } else if (item instanceof Magazine) {
                    Magazine magazine = (Magazine) item;
                    bw.write("MAGAZINE," + data + "," + magazine.getIssueNumber());
                } else if (item instanceof Newspaper) {
                    Newspaper newspaper = (Newspaper) item;
                    bw.write("NEWSPAPER," + data + "," + newspaper.getPublicationDate());
                }
                // Dodatno polje samo ako je stavka posudjena
                if (!item.isAvailable()) {
                    bw.write(",false");
                }
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
