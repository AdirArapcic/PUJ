package financeapp;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.ArrayList;

public class TransactionManager {

    private final MongoCollection<Document> collection;

    public TransactionManager() {
        MongoDatabase db = MongoDBConnection.getDatabase();
        collection = db.getCollection("transactions");
    }

    // Spremanje transakcije u bazu
    public void addTransaction(Transaction t) {
        collection.insertOne(t.toDocument());
    }

    // Citamo sve transakcije iz baze
    public ArrayList<Transaction> getAllTransactions() {
        ArrayList<Transaction> list = new ArrayList<>();
        MongoCursor<Document> cursor = collection.find().iterator();

        while (cursor.hasNext()) {
            Document d = cursor.next();

            list.add(new Transaction(
                    d.getString("Vrsta"),
                    d.getDouble("Iznos"),
                    d.getString("Opis")
            ));
        }

        cursor.close();
        return list;
    }

    public double getTotalIncome() {
        double total = 0;

        for (Transaction t : getAllTransactions()) {
            if (t.getType().equals("Prihod")) {
                total += t.getAmount();
            }
        }

        return total;
    }

    public double getTotalExpense() {
        double total = 0;

        for (Transaction t : getAllTransactions()) {
            if (t.getType().equals("Rashod")) {
                total += t.getAmount();
            }
        }

        return total;
    }
}