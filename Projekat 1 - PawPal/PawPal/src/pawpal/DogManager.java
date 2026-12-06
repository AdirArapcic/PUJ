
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

        int total = 0;
        for (Dog d : getAllDogs()) {
            total++;
        }

        if (total == 0) {
            addDog(new Dog("Rex", 3, "Mješanac", "U skloništu", "Srednji"));
            addDog(new Dog("Luna", 2, "Labrador", "U skloništu", "Veliki"));
            addDog(new Dog("Boris", 7, "Mješanac", "U skloništu", "Srednji"));
            addDog(new Dog("Zara", 1, "Husky", "U skloništu", "Veliki"));
        }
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

            String status = d.getString("status");
            if ("U sklonistu".equals(status)) {
                status = "U sklonistu";
            }
            if ("Na lijecenju".equals(status)) {
                status = "Na lijecenju";
            }

            Dog dog = new Dog(
                    d.getString("name"),
                    d.getInteger("age"),
                    d.getString("breed"),
                    status,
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
