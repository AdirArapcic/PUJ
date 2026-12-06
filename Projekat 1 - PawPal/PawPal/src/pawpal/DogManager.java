
package pawpal;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.ArrayList;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.types.ObjectId;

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

            Dog dog = new Dog(
                    d.getString("name"),
                    d.getInteger("age"),
                    d.getString("breed"),
                    d.getString("status"),
                    d.getString("size")
            );

            dog.setId(d.getObjectId("_id"));
            list.add(dog);
        }

        return list;
    }
    public boolean updateDog(ObjectId id, String name,
                             int age, String breed,
                             String status, String size) {

        var rezultat = collection.updateOne(
                Filters.eq("_id", id),
                Updates.combine(
                        Updates.set("name", name),
                        Updates.set("age", age),
                        Updates.set("breed", breed),
                        Updates.set("status", status),
                        Updates.set("size", size)
                )
        );

        if (rezultat.getMatchedCount() > 0) {
            return true;
        } else {
            return false;
        }
    }

    // Brisanje psa iz baze prema ID-u
    public boolean deleteDog(ObjectId id) {
        var rezultat = collection.deleteOne(
                Filters.eq("_id", id)
        );

        if (rezultat.getDeletedCount() > 0) {
            return true;
        } else {
            return false;
        }
    }
}
