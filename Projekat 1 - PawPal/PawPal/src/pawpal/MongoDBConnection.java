
package pawpal;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
//2.1 kreiranje klase za povezivanje sa bazom
public class MongoDBConnection {

    // Adresa i port nase baze
    private static final String URI = "mongodb://localhost:27017";

    //Naziv nase baze
    private static final String DB_NAME = "pawpalDB";
    // klijent za komunikaciju sa bazom
    private static MongoClient client = null;
    //2.2 Kreiranje metode za pristup baze (primjer iz finance app)
    public static MongoDatabase getDatabase() {
        // Ovdje provjeravamo da li klijent vec postoji.
        // Ako ne postoji onda ga kreiramo, tako da ne moramo
        // svaki put praviti novog klijenta za pristup bazi.
        if (client == null) {
            client = MongoClients.create(URI); //kreiranje mongodb klijenta preko adrese
        }
        return client.getDatabase(DB_NAME); //vraca bazu koju koristi nasa aplikacija
    }
}
