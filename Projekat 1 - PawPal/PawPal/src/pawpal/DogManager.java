package pawpal;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.ArrayList;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.types.ObjectId;

//2.3 Kreiranje klase za upravljanje podacima pasa bkv ko transactionmenager sto smo radili
public class DogManager {

    private final MongoCollection<Document> collection; //Kolekcija dokumenata
    //u kojoj cuvamo podatke o svim psima

    public DogManager() { // 2.4. Ovo je konstruktor za pristup bazi i odabir kolekcije
        MongoDatabase db = MongoDBConnection.getDatabase(); //Ovo je metod iz MDBC klase za pristup
        collection = db.getCollection("dogs"); //Ovdje odaberemo kolekciju dogs u kojoj cuvamo dokumente

        int total = 0; // 5.1 brojac za provjeru br. psa u bazi
        for (Dog d : getAllDogs()) { // 5.2. for petlja za brojanje svi pasa u bazi
            total++;
        }

        if (total == 0) { // Znaci kada nemamo ni jednog psa ucitano u bazi onda pravi 4 nova
            addDog(new Dog("Rex", 3, "Mješanac", "U sklonistu", "Srednji"));
            addDog(new Dog("Luna", 2, "Labrador", "U sklonistu", "Veliki"));
            addDog(new Dog("Boris", 7, "Mješanac", "U sklonistu", "Srednji"));
            addDog(new Dog("Zara", 1, "Husky", "U sklonistu", "Veliki"));
        }
    }

    // 3.3. kreiranje metode za dodavanje psa
    public void addDog(Dog dog) {
        collection.insertOne(dog.toDocument()
        );
    } //pretvaramo objekat psa u dokument
    //i spremamo ga u mongo kolekciju

    // 4.1 Ucitavanje svih pasa iz baze
    public ArrayList<Dog> getAllDogs() {
        ArrayList<Dog> list = new ArrayList<>(); // kreiranje prazne liste gdje cemo ubaciti pse iz baze

        // 4.2 Ovdje pomocu find pronalazimo sve dokumente iz kolekcije,
        // a iterator nam omogucava da prolazimo kroz njih jedan po jedan.
        // Isti princip kao u finance app vjezbi.
        MongoCursor<Document> cursor = collection.find().iterator();

        // While petlja se izvrsava sve dok imamo jos dokumenata
        // koje nismo procitali iz baze.
        // Pomocu cursor.next uzimamo sljedeci dokument i spremamo ga u d.
        while (cursor.hasNext()) {
            Document d = cursor.next();

            // 4.3 Iz dokumenta d uzimamo trenutni status psa
            // i spremamo ga u String varijablu status.
            String status = d.getString("status");

            if ("U sklonistu".equals(status)) {
                status = "U sklonistu";
            }

            if ("Na lijecenju".equals(status)) {
                status = "Na lijecenju";
            }

            // 4.4 Posto smo podatke procitali iz baze kao dokument,
            // sada pravimo objekat klase Dog od tih podataka.
            // Koristimo getString za tekstualne podatke,
            // a getInteger za dob psa jer je ona cijeli broj.
            Dog dog = new Dog(
                    d.getString("name"),
                    d.getInteger("age"),
                    d.getString("breed"),
                    status,
                    d.getString("size")
            );

            // 4.6.sve Pomocu getObjectId uzimamo jedinstveni ID dokumenta iz baze.
            // Nakon toga pomocu setId iz klase Dog dodjeljujemo taj ID
            // objektu psa da bi znali kojeg psa kasnije mijenjamo ili brisemo.
            dog.setId(d.getObjectId("_id"));
            // Dodajemo objekat psa kojeg smo upravo napravili u nasu listu.
            // Ovo se ponavlja za svakog psa kojeg imamo u bazi.
            list.add(dog);
        }

        // Kada petlja zavrsi vracamo listu svih pasa
        // koju kasnije koristimo u tabeli, statistici i exportu.
        return list;
    }
    // 9.1 Kreiranje metode za azuriranje podataka psa (DB vjezba str. 8).
    // Metoda prima ID psa i njegove nove podatke.
    // Koristimo boolean da bi znali da li je pas pronadjen u bazi.
    public boolean updateDog(ObjectId id, String name,
                             int age, String breed,
                             String status, String size) {

        // 9.2 Pomocu updateOne mijenjamo podatke jednog dokumenta
        // u nasoj kolekciji, a rezultat operacije spremamo u rezultat.
        var rezultat = collection.updateOne(
                // 9.2 Ovdje trazimo psa po njegovom jedinstvenom ID-u.
                // Ne trazimo ga po imenu jer vise pasa moze imati isto ime.
                Filters.eq("_id", id),
                // 9.3 Pomocu combine spajamo sve izmjene koje zelimo napraviti,
                // a pomocu set postavljamo nove vrijednosti atributa psa.
                Updates.combine(
                        Updates.set("name", name),
                        Updates.set("age", age),
                        Updates.set("breed", breed),
                        Updates.set("status", status),
                        Updates.set("size", size)
                )
        );

        // 9.4 Provjeravamo da li je pronadjen dokument sa tim ID-em.
        // Ako jeste vracamo true, a ako nije vracamo false,
        // tako da u PawPalForm klasi znamo koju poruku prikazati.
        if (rezultat.getMatchedCount() > 0) {
            return true;
        } else {
            return false;
        }
    }

    // 10.1 Brisanje psa iz baze prema ID-u
    // Metoda za brisanje psa iz baze (DB vjezba str. 9).
    // Za razliku od azuriranja ovdje nam je potreban samo ID psa.
    public boolean deleteDog(ObjectId id) {
        // 10.2 Pomocu Filters.eq pronalazimo dokument po ID-u,
        // a deleteOne brise taj dokument iz nase kolekcije.
        var rezultat = collection.deleteOne(
                Filters.eq("_id", id)
        );

        // 10.3 Provjeravamo koliko je dokumenata obrisano.
        // Ako je obrisan dokument vracamo true, u suprotnom false.
        // Rezultat koristimo kasnije u dugmetu za brisanje.
        if (rezultat.getDeletedCount() > 0) {
            return true;
        } else {
            return false;
        }
    }
}
