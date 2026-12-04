
package pawpal;

import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class Main {
    public static void main(String[] args) {

        MongoDatabase database = MongoDBConnection.getDatabase();

        database.runCommand(new Document("ping", 1));

        System.out.println("Uspjesno povezivanje!");
        System.out.println(database.getName());
    }
}
