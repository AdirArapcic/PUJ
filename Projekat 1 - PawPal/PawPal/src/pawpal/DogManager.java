
package pawpal;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.ArrayList;

public class DogManager {

    private final MongoCollection<Document> collection;

    public DogManager() {
        MongoDatabase db = MongoDBConnection.getDatabase();
        collection = db.getCollection("dogs");
    }

    // Dodavanje psa u bazu
    public void addDog(Dog dog) {
        collection.insertOne(dog.toDocument());
    }

    // Ucitavanje svih pasa iz baze
    public ArrayList<Dog> getAllDogs() {
        ArrayList<Dog> list = new ArrayList<>();

        MongoCursor<Document> cursor = collection.find().iterator();

        while (cursor.hasNext()) {
            Document d = cursor.next();

            list.add(new Dog(
                    d.getString("name"),
                    d.getInteger("age"),
                    d.getString("breed"),
                    d.getString("status"),
                    d.getString("size")
            ));
        }

        return list;
    }
}
